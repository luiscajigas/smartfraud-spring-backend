package com.smartfraud.service;

import com.smartfraud.dto.TransaccionCrearDTO;
import com.smartfraud.dto.TransaccionDTO;
import java.util.List;

public interface ITransaccionService {
    TransaccionDTO crear(TransaccionCrearDTO request);
    List<TransaccionDTO> listarMias();
    List<TransaccionDTO> listarTodas();
}
