package Gimnasio.Fitness.controller;

import Gimnasio.Fitness.domain.Servicio;
import Gimnasio.Fitness.repository.CategoriaRepository;
import Gimnasio.Fitness.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.Optional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/servicio")
public class ServicioController {

    @Autowired
    private ServicioRepository servicioRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @RequestMapping("/listado")
    public String listado(Model model){

        model.addAttribute("servicios", servicioRepository.findAll());
        model.addAttribute("categorias", categoriaRepository.findAll());
        model.addAttribute("servicio", new Servicio());

        return "servicio/listado";
    }
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Servicio servicio) {

        servicioRepository.save(servicio);
        return "redirect:/servicio/listado";
}
    @GetMapping("/modificar/{id}")
    public String modificar(@PathVariable Integer id, Model model) {

        Optional<Servicio> servicio = servicioRepository.findById(id);

        if (servicio.isEmpty()) {
            return "redirect:/servicio/listado";
    }

        model.addAttribute("servicio", servicio.get());
        model.addAttribute("categorias", categoriaRepository.findAll());

            return "servicio/modifica";
}
    @PostMapping("/eliminar")
    public String eliminar(@RequestParam Integer id) {

        servicioRepository.deleteById(id);
        return "redirect:/servicio/listado";
}
}