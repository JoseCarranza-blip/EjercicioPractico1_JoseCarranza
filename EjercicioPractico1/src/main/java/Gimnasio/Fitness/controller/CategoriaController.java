package Gimnasio.Fitness.controller;

import Gimnasio.Fitness.domain.Categoria;
import Gimnasio.Fitness.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import java.util.Optional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/categoria")
public class CategoriaController {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @RequestMapping("/listado")
    public String listado(Model model) {

        model.addAttribute("categorias", categoriaRepository.findAll());
        model.addAttribute("categoria", new Categoria());

        return "categoria/listado";
    }
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Categoria categoria) {

        categoriaRepository.save(categoria);

    return "redirect:/categoria/listado";
}
    @GetMapping("/modificar/{id}")
    public String modificar(@PathVariable Integer id, Model model) {

        Optional<Categoria> categoria = categoriaRepository.findById(id);

    if (categoria.isEmpty()) {
        return "redirect:/categoria/listado";
    }

    model.addAttribute("categoria", categoria.get());

    return "categoria/modifica";
}
    @PostMapping("/eliminar")
    public String eliminar(@RequestParam Integer id) {

        categoriaRepository.deleteById(id);
        return "redirect:/categoria/listado";
}
}
