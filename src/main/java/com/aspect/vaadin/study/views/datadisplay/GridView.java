package com.aspect.vaadin.study.views.datadisplay;

import com.aspect.vaadin.study.data.Person;
import com.aspect.vaadin.study.views.common.ui.util.abstractcomponent.ComponentView;
import com.aspect.vaadin.study.views.main.MainLayout;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Html;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.accordion.AccordionPanel;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import org.checkerframework.checker.units.qual.A;

import java.util.List;

@Route(value = "grid-view", layout = MainLayout.class)
public class GridView extends ComponentView {

    @Override
    protected String getTitle() {
        return "Grid Component";
    }

    @Override
    protected String getDescription() {
        return "Vaadin Grid is a component for displaying tabular data, including various enhancements to grid renderings.";
    }

    @Override
    protected Component createComponent() {
        Accordion gridDemo = new Accordion();
        H2 desc1 =
                new H2("Demo Grid Component - Automatic column generation");
        Grid<Person> personGrid1 = new Grid<>(Person.class);
        personGrid1.setItems(createSampleDateOfPerson());
        AccordionPanel demo1 = new AccordionPanel("Grid Demo 1",
                new VerticalLayout(desc1,personGrid1));
        demo1.setWidthFull();


        H2 desc2 =
                new H2("Demo Grid Component - Manual column definition (more control)");
        Grid<Person> personGrid2 = new Grid<>();
        personGrid2.addColumn(Person::getFirstName).setHeader(new H4("First Name"));
        personGrid2.addColumn(Person::getLastName).setHeader(new H4("Last Name"));
        personGrid2.addColumn(Person::getEmail).setHeader(new H4("Email Address"));
        personGrid2.setItems(createSampleDateOfPerson());

        gridDemo.add(demo1);
        VerticalLayout verticalLayout = new VerticalLayout();
        verticalLayout.add(gridDemo, desc2, personGrid2);
        return verticalLayout;
    }

    @Override
    protected String getSourceCode() {
        return """
                Paragraph paragraph = new Paragraph();
                paragraph.setText("Demo Grid Component");
                
                Grid<Person> personGrid = new Grid<>(Person.class);
                personGrid.setItems(createSampleDateOfPerson());
                
                VerticalLayout verticalLayout = new VerticalLayout();
                verticalLayout.add(paragraph, personGrid);
                """;
    }

    private List<Person> createSampleDateOfPerson() {
        return List.of(
                new Person("Aspect", "Jump", "aspect@test.com"),
                new Person("Wellingtoncs86", "User", "Wellingtoncs86@test.com"),
                new Person("amts", "User", "amts@test.com"),
                new Person("Rommel", "Dacillio", "Rommel@test.com"),
                new Person("BIBAS", "ART", "BIBAS@test.com"),
                new Person("JustinB", "ph", "JustinB@test.com"),
                new Person("markue", "user", "markue@test.com"),
                new Person("Ryle", "haha", "Ryle@test.com"),
                new Person("Ice", "Cream", "Ice@test.com"),
                new Person("itz", "me", "itz@test.com")
        );
    }
}
