package mscontrataseguros.com.br.java.adapters.controller;

import mscontrataseguros.com.br.java.adapters.dto.SeguroRequest;
import mscontrataseguros.com.br.java.adapters.dto.SeguroResponse;
import mscontrataseguros.com.br.java.core.model.TipoSeguroEnum;
import mscontrataseguros.com.br.java.core.port.in.ContrataSeguroInterface;
import mscontrataseguros.com.br.java.core.port.in.SimulaContatacaoInterface;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/seguros")
public class SeguroController {

    private final ContrataSeguroInterface contratar;
    private final SimulaContatacaoInterface simular;

    public SeguroController(ContrataSeguroInterface contratar, SimulaContatacaoInterface simular) {
        this.contratar = contratar;
        this.simular = simular;
    }

    @PostMapping("/simular")
    public SeguroResponse simular(@RequestBody SeguroRequest req) {
        return simular.simular(req.clienteId(), TipoSeguroEnum.valueOf(req.tipoSeguro()));
    }

    @PostMapping("/contratar")
    public SeguroResponse contratar(@RequestBody SeguroRequest req) {
        return SeguroResponse.de(contratar.contratar(req.clienteId(), req.tipoSeguro()));
    }

}
