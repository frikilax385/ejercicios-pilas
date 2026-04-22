import java.util.Stack;

public class ejemplopila2{
    public static void main(String[] args){
        string expresion = "((6+5)*2)";

        if (balance(expresion)){
            system.out.println("La expresion esta balanceada");

        else{
            system.out.println("La expresion no esta balanceada");
        }
    }
    static boolean balance(String expr){
        stack<character> pila= new stack<>();

        for (char i: expr.tochararray()){
            if (i =='(') pila.push(i);
            else if (i==')'){
                if(pila.isempty()) return false;
                pila.pop();
            }
            }
            return pila.isempty();
        }
    }
}