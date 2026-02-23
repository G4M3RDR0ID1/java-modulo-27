import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

public class Main {

    public static void main(String[] args) throws InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchMethodException, NoSuchFieldException, ClassNotFoundException {


        //* Instanciar a classe via Reflection
        Class<?> clazz = Class.forName("Carrinho");
        Object carrinho = clazz.getDeclaredConstructor().newInstance();

        //Acessar o campo privado prodtos
        Field fieldProdutos = clazz.getDeclaredField("produtos");
        fieldProdutos.setAccessible(true);

        //Cria a lista (ArrayList) via Reflection
        Class<?> arraylistClass = Class.forName("java.util.ArrayList");
        Object lista = arraylistClass.getDeclaredConstructor().newInstance();

        //Injetar a lista dentro do carrinho
        fieldProdutos.set(carrinho, lista);

        //Criar objetos Produto via Reflection

        Class<?> produtoClass = Class.forName("Produto");
        Constructor<?> produtoConstructor = produtoClass.getConstructor(String.class);

        Object p1 = produtoConstructor.newInstance("Arroz");
        Object p2 = produtoConstructor.newInstance("Feijão");
        Object p3 = produtoConstructor.newInstance("Macarrao");

        //* Coloque objetos (pode ser do tipo que você quiser) na lista criada via reflection;

        List<Object> listaProdutos = (List<Object>) fieldProdutos.get(carrinho);

        listaProdutos.add(p1);
        listaProdutos.add(p2);
        listaProdutos.add(p3);

        //* Também usando reflection, itere a lista exibindo seus valores no console.

        // Pega a classe REAL da lista (ArrayList que foi criada dinamicamente)
        Class<?> listaClass = listaProdutos.getClass();

        // Método size()
        java.lang.reflect.Method sizeMethod = listaClass.getMethod("size");

        // Método get(int index)
        java.lang.reflect.Method getMethod = listaClass.getMethod("get", int.class);

        // Descobre o tamanho da lista via Reflection
        int tamanho = (int) sizeMethod.invoke(listaProdutos);

        // Itera usando Reflection
        for (int i = 0; i < tamanho; i++) {
            Object item = getMethod.invoke(listaProdutos, i);
            System.out.println(item);
        }
    }

}