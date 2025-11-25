package io.github.cursodsousa.icompras.faturamento.service;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import io.github.cursodsousa.icompras.faturamento.model.Pedido;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@Service
public class NotafiscalService {

    @Value("classpath:reports/nota-fiscal.jrxml")
    private Resource notaFiscal;

    @Value("classpath:reports/logo.png")
    private Resource logo;

    public byte[] gerarNota(Pedido pedido){
        try (InputStream inputStream = notaFiscal.getInputStream()) {

            Map<String, Object> params = new HashMap<>();
            params.put("NOME", pedido.cliente().nome());
            params.put("CPF", pedido.cliente().cpf());
            params.put("LOGRADOURO", pedido.cliente().logradouro());
            params.put("NUMERO", pedido.cliente().numero());
            params.put("BAIRRO", pedido.cliente().bairro());
            params.put("EMAIL", pedido.cliente().email());
            params.put("TELEFONE", pedido.cliente().telefone());

            params.put("DATA_PEDIDO", pedido.data());
            params.put("TOTAL_PEDIDO", pedido.total());

            params.put("LOGO", logo.getFile().getAbsolutePath());

            var datasource = new JRBeanCollectionDataSource(pedido.itens());

            JasperReport compileReport = JasperCompileManager.compileReport(inputStream);
            JasperPrint fillReport = JasperFillManager.fillReport(compileReport, params, datasource);

            return JasperExportManager.exportReportToPdf(fillReport);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    
}
