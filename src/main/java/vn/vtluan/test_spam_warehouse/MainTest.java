package vn.vtluan.test_spam_warehouse;

import java.util.List;

import vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.factory.DarkFactory;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.factory.GUIFactory;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.factory.LightFactory;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.product.Button;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.product.Checkbox;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.builder.builder.ComputerBuilder;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.builder.builder.GamingComputerBuilder;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.builder.builder.OfficeComputerBuilder;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.builder.director.ComputerDirector;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.builder.product.Computer;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.factory_method.creator.ConcreteCreatorA;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.factory_method.creator.ConcreteCreatorB;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.factory_method.creator.Creator;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.prototype.Circle;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.singleton.AppConfig;

import vn.vtluan.test_spam_warehouse.design_pattern.structural.adapter.AudioPlayer;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.bridge.abstraction.Shape;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.bridge.abstraction.Square;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.bridge.implementor.BlueColor;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.bridge.implementor.RedColor;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.composite.Directory;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.composite.File;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.decorator.Beverage;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.decorator.Espresso;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.decorator.MilkDecorator;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.decorator.SugarDecorator;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.facade.HomeTheaterFacade;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.facade.subsystem.Amplifier;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.facade.subsystem.DvdPlayer;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.facade.subsystem.Projector;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.flyweight.Tree;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.flyweight.TreeFactory;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.proxy.Image;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.proxy.ProxyImage;

import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.chain_of_responsibility.Level1Handler;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.chain_of_responsibility.Level2Handler;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.chain_of_responsibility.Level3Handler;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.chain_of_responsibility.SupportHandler;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.command.Light;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.command.LightOffCommand;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.command.LightOnCommand;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.command.RemoteControl;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.interpreter.AddExpression;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.interpreter.Expression;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.interpreter.NumberExpression;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.interpreter.SubtractExpression;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.iterator.NameCollection;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.iterator.NameIterator;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.mediator.ChatMediator;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.mediator.ChatRoomMediator;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.mediator.User;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.memento.History;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.memento.TextEditor;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.observer.PhoneDisplay;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.observer.TvDisplay;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.observer.WeatherStation;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.state.OrderContext;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.strategy.CreditCardPayment;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.strategy.PaypalPayment;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.strategy.ShoppingCart;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.template_method.CsvDataProcessor;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.template_method.DataProcessor;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.template_method.JsonDataProcessor;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.visitor.Book;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.visitor.Fruit;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.visitor.PriceVisitor;
import vn.vtluan.test_spam_warehouse.design_pattern.behavioral.visitor.ShopItem;

public class MainTest {

    public static void main(String[] args) {
        runCreationalDemos();
        runStructuralDemos();
        runBehavioralDemos();
    }

    // ================= CREATIONAL =================

    private static void runCreationalDemos() {
        //factoryMethodDemo();
        abstractFactoryDemo();
        builderDemo();
        prototypeDemo();
        singletonDemo();
    }

    private static void factoryMethodDemo() {
        // Client chi lam viec voi kieu tru tuong Creator, khong biet ConcreteCreatorA/B ben trong
        Creator creatorA = new ConcreteCreatorA();
        creatorA.produceProduct();

        Creator creatorB = new ConcreteCreatorB();
        creatorB.produceProduct();
    }

    private static void abstractFactoryDemo() {
        // Client chi lam viec voi GUIFactory, doi factory la doi ca ho san pham (Button + Checkbox) cung theme
        GUIFactory lightFactory = new LightFactory();
        renderUi(lightFactory);

        GUIFactory darkFactory = new DarkFactory();
        renderUi(darkFactory);
    }

    private static void renderUi(GUIFactory factory) {
        Button button = factory.createButton();
        Checkbox checkbox = factory.createCheckbox();
        System.out.println("Rendered: " + button.paint() + " + " + checkbox.paint());
    }

    private static void builderDemo() {
        // Director dieu khien thu tu lap rap, Builder quyet dinh tung buoc duoc thuc hien nhu the nao
        ComputerDirector director = new ComputerDirector();

        ComputerBuilder gamingBuilder = new GamingComputerBuilder();
        director.constructGamingComputer(gamingBuilder);
        Computer gamingComputer = gamingBuilder.getResult();
        System.out.println("Built: " + gamingComputer);

        ComputerBuilder officeBuilder = new OfficeComputerBuilder();
        director.constructOfficeComputer(officeBuilder);
        Computer officeComputer = officeBuilder.getResult();
        System.out.println("Built: " + officeComputer);
    }

    private static void prototypeDemo() {
        // Clone tu mot prototype co san thay vi goi lai constructor + set tung field
        Circle original = new Circle(10, "Red");
        Circle copy = (Circle) original.clone();
        copy.setColor("Blue");
        copy.setRadius(20);

        System.out.println("Original: " + original.draw());
        System.out.println("Clone: " + copy.draw());
    }

    private static void singletonDemo() {
        AppConfig config1 = AppConfig.getInstance();
        AppConfig config2 = AppConfig.getInstance();

        config1.setEnvironment("production");

        System.out.println("config1 == config2: " + (config1 == config2));
        System.out.println("config2.environment: " + config2.getEnvironment());
    }

    // ================= STRUCTURAL =================

    private static void runStructuralDemos() {
        adapterDemo();
        bridgeDemo();
        compositeDemo();
        decoratorDemo();
        facadeDemo();
        flyweightDemo();
        proxyDemo();
    }

    private static void adapterDemo() {
        // AudioPlayer chi biet phat mp3; vlc/mp4 duoc uy quyen cho MediaAdapter ben trong
        AudioPlayer audioPlayer = new AudioPlayer();
        audioPlayer.play("mp3", "song.mp3");
        audioPlayer.play("mp4", "movie.mp4");
        audioPlayer.play("vlc", "clip.vlc");
        audioPlayer.play("avi", "unsupported.avi");
    }

    private static void bridgeDemo() {
        // Circle o day thuoc bridge.abstraction, dung ten day du de tranh trung voi creational.prototype.Circle da import
        Shape redCircle = new vn.vtluan.test_spam_warehouse.design_pattern.structural.bridge.abstraction.Circle(new RedColor());
        Shape blueSquare = new Square(new BlueColor());
        System.out.println(redCircle.draw());
        System.out.println(blueSquare.draw());
    }

    private static void compositeDemo() {
        Directory root = new Directory("root");
        Directory docs = new Directory("docs");
        docs.add(new File("resume.pdf")).add(new File("cover_letter.docx"));
        root.add(docs).add(new File("readme.md"));

        System.out.println(root.display(""));
    }

    private static void decoratorDemo() {
        // Chong nhieu lop decorator len Espresso goc, moi lop them mo ta + chi phi rieng
        Beverage beverage = new SugarDecorator(new MilkDecorator(new Espresso()));
        System.out.println(beverage.getDescription() + " = " + beverage.cost());
    }

    private static void facadeDemo() {
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(new Amplifier(), new DvdPlayer(), new Projector());
        homeTheater.watchMovie("Inception");
        homeTheater.endMovie();
    }

    private static void flyweightDemo() {
        Tree t1 = new Tree(1, 1, TreeFactory.getTreeType("Oak", "Green", "Rough"));
        Tree t2 = new Tree(2, 3, TreeFactory.getTreeType("Oak", "Green", "Rough"));
        Tree t3 = new Tree(5, 5, TreeFactory.getTreeType("Pine", "DarkGreen", "Smooth"));

        System.out.println(t1.draw());
        System.out.println(t2.draw());
        System.out.println(t3.draw());
        System.out.println("Distinct TreeType instances: " + TreeFactory.typeCount());
    }

    private static void proxyDemo() {
        // RealImage chi duoc tao (va "load") o lan display() dau tien, khong phai luc khoi tao ProxyImage
        Image image = new ProxyImage("photo.jpg");
        System.out.println("First display call:");
        image.display();
        System.out.println("Second display call:");
        image.display();
    }

    // ================= BEHAVIORAL =================

    private static void runBehavioralDemos() {
        chainOfResponsibilityDemo();
        commandDemo();
        interpreterDemo();
        iteratorDemo();
        mediatorDemo();
        mementoDemo();
        observerDemo();
        stateDemo();
        strategyDemo();
        templateMethodDemo();
        visitorDemo();
    }

    private static void chainOfResponsibilityDemo() {
        SupportHandler chain = new Level1Handler();
        chain.setNext(new Level2Handler()).setNext(new Level3Handler());

        chain.handle(1, "Forgot password");
        chain.handle(3, "Server outage");
        chain.handle(5, "Unknown critical issue");
    }

    private static void commandDemo() {
        Light light = new Light();
        RemoteControl remote = new RemoteControl();

        remote.pressButton(new LightOnCommand(light));
        remote.pressButton(new LightOffCommand(light));
    }

    private static void interpreterDemo() {
        // (5 + (10 - 3))
        Expression expression = new AddExpression(
                new NumberExpression(5),
                new SubtractExpression(new NumberExpression(10), new NumberExpression(3)));
        System.out.println("Interpreted result: " + expression.interpret());
    }

    private static void iteratorDemo() {
        NameCollection collection = new NameCollection("Alice", "Bob", "Charlie");
        NameIterator iterator = collection.createIterator();
        while (iterator.hasNext()) {
            System.out.println("Name: " + iterator.next());
        }
    }

    private static void mediatorDemo() {
        ChatMediator chatRoom = new ChatRoomMediator();
        User alice = new User("Alice", chatRoom);
        User bob = new User("Bob", chatRoom);

        alice.send("Hi Bob!");
    }

    private static void mementoDemo() {
        TextEditor editor = new TextEditor();
        History history = new History();

        editor.type("Hello");
        history.push(editor.save());
        editor.type(" World");
        System.out.println("Before undo: " + editor.getContent());

        editor.restore(history.pop());
        System.out.println("After undo: " + editor.getContent());
    }

    private static void observerDemo() {
        WeatherStation station = new WeatherStation();
        station.registerObserver(new PhoneDisplay());
        station.registerObserver(new TvDisplay());

        station.setTemperature(30.5f);
    }

    private static void stateDemo() {
        OrderContext order = new OrderContext();
        System.out.println("State: " + order.currentState());
        order.advance();
        System.out.println("State: " + order.currentState());
        order.advance();
        System.out.println("State: " + order.currentState());
    }

    private static void strategyDemo() {
        ShoppingCart cart = new ShoppingCart();
        cart.setPaymentStrategy(new CreditCardPayment());
        cart.checkout(100000);

        cart.setPaymentStrategy(new PaypalPayment());
        cart.checkout(50000);
    }

    private static void templateMethodDemo() {
        DataProcessor csvProcessor = new CsvDataProcessor();
        csvProcessor.process();

        DataProcessor jsonProcessor = new JsonDataProcessor();
        jsonProcessor.process();
    }

    private static void visitorDemo() {
        List<ShopItem> items = List.of(
                new Book("Clean Code", 150000),
                new Fruit("Apple", 40000, 2));

        PriceVisitor priceVisitor = new PriceVisitor();
        for (ShopItem item : items) {
            item.accept(priceVisitor);
        }
        System.out.println("Total price: " + priceVisitor.getTotal());
    }
}
