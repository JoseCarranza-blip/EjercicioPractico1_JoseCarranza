package Gimnasio.Fitness.controller;

import Gimnasio.Fitness.domain.Reserva;
import Gimnasio.Fitness.repository.ReservaRepository;
import Gimnasio.Fitness.repository.ServicioRepository;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reserva")
public class ReservaController {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private ServicioRepository servicioRepository;

    @RequestMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("reservas", reservaRepository.findAll());
        model.addAttribute("servicios", servicioRepository.findAll());
        model.addAttribute("reserva", new Reserva());

        return "reserva/listado";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Reserva reserva) {
        reservaRepository.save(reserva);
        return "redirect:/reserva/listado";
    }

    @GetMapping("/modificar/{id}")
    public String modificar(@PathVariable Integer id, Model model) {
        Optional<Reserva> reserva = reservaRepository.findById(id);

        if (reserva.isEmpty()) {
            return "redirect:/reserva/listado";
        }

        model.addAttribute("reserva", reserva.get());
        model.addAttribute("servicios", servicioRepository.findAll());

        return "reserva/modifica";
    }
}