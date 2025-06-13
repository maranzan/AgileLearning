package gal.ast.export;

import java.util.List;

import gal.ast.AST;
import gal.ast.Actions;
import gal.ast.Argument;
import gal.ast.Automaton;
import gal.ast.Behaviour;
import gal.ast.BinaryOp;
import gal.ast.Category;
import gal.ast.Condition;
import gal.ast.Direction;
import gal.ast.Dollar;
import gal.ast.Expression;
import gal.ast.Field;
import gal.ast.FunCall;
import gal.ast.IVisitor;
import gal.ast.Key;
import gal.ast.Mode;
import gal.ast.Opposite;
import gal.ast.State;
import gal.ast.Terminal;
import gal.ast.Transition;
import gal.ast.UnaryOp;
import gal.ast.Underscore;
import gal.ast.Value;

public class TODO_Ast2FSM implements IVisitor{
	
	
	@Override
	public Object build(Terminal name) {
		return name;
	}

	@Override
	public Object build(Category cat) {
		return cat;
	}

	@Override
	public Object build(Direction dir) {
		return dir;
	}

	@Override
	public Object build(Key key) {
		return key;
	}

	@Override
	public Object build(Value v) {
		return v;
	}

	@Override
	public Object build(Underscore u) {
		return u;
	}

	@Override
	public Object build(Dollar d) {
		return d;
	}

	@Override
	public Object build(Field f, Object dollar, Object field_name) {
		return f;
	}

	@Override
	public void enter(Opposite o) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void exit(Opposite o) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Object build(Opposite o, Object operand) {
		return o;
	}

	@Override
	public void enter(FunCall funcall) {
	//
		
	}

	@Override
	public void visit(FunCall funcall) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void exit(FunCall funcall) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Object build(FunCall funcall, List<Object> arguments) {
		for(Object f : arguments) {
			funcall.parameters.add((Argument) f);
		}
		return funcall;
	}

	@Override
	public void enter(BinaryOp binop) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visit(BinaryOp binop) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void exit(BinaryOp binop) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Object build(BinaryOp binop, Object left, Object right) {
		binop.left_operand = (Expression) left;
		binop.right_operand = (Expression) right;
		return binop;
	}

	@Override
	public void enter(UnaryOp unop) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void exit(UnaryOp unop) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Object build(UnaryOp unop, Object expression) {
		unop.operand = (Expression) expression;
		return unop;
	}

	@Override
	public Object build(State state) {
		return state;
	}

	@Override
	public void enter(Mode mode) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visit(Mode mode) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void exit(Mode mode) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Object build(Mode mode, Object source_state, Object behaviour) {
		mode.state = (State) source_state;
		mode.behaviour = (Behaviour) behaviour;
		return mode;
	}

	@Override
	public Object build(Behaviour behaviour, List<Object> transitions) {
		for(Object f : transitions) {
			((List<Object>) behaviour).add(f);
		}
		return behaviour;
	}

	@Override
	public void enter(Condition condition) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void exit(Condition condition) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Object build(Condition condition, Object expression) {
		condition
	}

	@Override
	public void enter(Actions action) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visit(Actions action) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void exit(Actions action) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Object build(Actions action, String operator, List<Object> funcalls) {
		action.operator = operator;
		for(Object f : funcalls) {
			action.add((FunCall) f);
		}
		return action;
	}

	@Override
	public void enter(Transition transition) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visit(Transition transition) {
		System.out.println("aaaaaaaa zbi j'ai vu une transition");
		
	}

	@Override
	public void exit(Transition transition) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Object build(Transition transition, Object condition, Object action, Object target_state) {
		transition.condition = (Condition) condition;
		transition.actions = (Actions) action;
		transition.target = (State) target_state;
		return transition;
	}

	@Override
	public void enter(Automaton automaton) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visit(Automaton automaton) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void exit(Automaton automaton) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Object build(Automaton automaton, Object initial_state_name, List<Object> modes) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void enter(AST ast) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void exit(AST ast) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Object build(AST ast, List<Object> automata) {
		// TODO Auto-generated method stub
		return null;
	} //implements IVisitor {

}
