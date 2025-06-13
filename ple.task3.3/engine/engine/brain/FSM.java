package engine.brain;

import java.util.List;

import engine.model.Entity;



class FSM {
	//Bot bot;
	//Mode current;
	List<Mode> modes;

	public FSM(Bot b) {
		this.bot = b;
	}

	boolean transit(Bot b) {
		b.state 
		for (Transition t : current.transitions) {
			if (t.condition.eval(bot.e)) {
				t.action.exec(bot.e);
				return true;
			}
		}
		return false;
		// parcourt les transitions de la FSM associées au mode / à l'état courant du
		// bot
		// afin de trouver une transition « condition? action: état cible » faisable
		// - dont la condition est satisfaite et
		// - dont l'action est autorisée
		// si aucune transition n'est possible, on retourne false
		// si une transition est possible on demande au stunt d'effectuer l'action
		// et on met à jour l'état du bot
	}

	/*
	 * [canonical] returns the unique Mode of the FSM corresponding to the given
	 * name. It creates a new Mode if it does not already exists in [modes].
	 */
	Mode canonical(String name) {
		for(Mode m : modes) {
			if(m.getClass().getSimpleName().equals(name)) {
				return m;
			}
		}
		return current;
	}
}
class Mode {
	State state;
	List<Transition> transitions;

	void add(ConditionGAL condition, ActionGAL action, State cible) {
		Transition t = new Transition();
		t.action = action;
		t.condition = condition;
		transitions.add(t);
	}
}

abstract class ActionGAL {

	/*
	 * [exec] execute the action on the behalf of the acting entity using non-null
	 * parameters of action.
	 */
	abstract void exec(Entity e);
}

class State {
	String name;
}

class Move extends ActionGAL {

	// The optional parameters of a Move
	Direction d; // its direction
	int i; // a number of step

	// plusieurs constructeurs

	Move() {
		d = Direction.F;
		i = 1;
	}

	Move(Direction d, int i) {
		this.d = d;
		this.i = i;
	}

	// REQUIRED

	void exec(Entity e) {
		e.stunt.move(d, i);
	}
}

abstract class ConditionGAL {

	abstract boolean eval(Entity e);
}

class Cell extends ConditionGAL {

	Direction dir;
	int radius;
	Category cat;

	// plusieurs constructeurs

	Cell(Direction d, Category c) {
		dir = d;
		cat = c;
	}

	Cell(Direction d, Category c, int r) {
		radius = r;
		dir = d;
		cat = c;
	}

	// REQUIRED
	boolean eval(Entity e) {
		return e.bot.cell(dir, radius, cat);
	}

}

class Closest extends ConditionGAL {

	@Override
	boolean eval(Entity e) {
		return e.m_model.player().equals(e);
	}
}

class Conjonction extends ConditionGAL {
	
	
	// FIELDS
		ConditionGAL cond1, cond2;
		
	// CONSTRUCTOR
	Conjonction(ConditionGAL c1, ConditionGAL c2){
		cond1 = c1;
		cond2 = c2;
	}

	

	// REQUIRED
	boolean eval(Entity e){
        return  cond1.eval(e) && cond2.eval(e) ;
    }
}

class Transition {
	ConditionGAL condition;
	ActionGAL action;
	Mode target;
}