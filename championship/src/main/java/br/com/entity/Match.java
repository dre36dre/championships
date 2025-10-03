package br.com.entity;

import jakarta.persistence.*;

@Entity
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Club home;

    @ManyToOne
    private Club visitor;

    private int homeGoals;
    private int visitorGoals;

    public Match() {}

    public Match(Club home, Club visitor, int homeGoals, int visitorGoals) {
        this.home = home;
        this.visitor = visitor;
        this.homeGoals = homeGoals;
        this.visitorGoals = visitorGoals;
    }

    public void play() {
        home.updateMatch(homeGoals, visitorGoals);
        visitor.updateMatch(visitorGoals, homeGoals);
    }

    public String showResult() {
        return home.getName() + " " + homeGoals + " x " + visitorGoals + " " + visitor.getName();
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Club getHome() {
		return home;
	}

	public void setHome(Club home) {
		this.home = home;
	}

	public Club getVisitor() {
		return visitor;
	}

	public void setVisitor(Club visitor) {
		this.visitor = visitor;
	}

	public int getHomeGoals() {
		return homeGoals;
	}

	public void setHomeGoals(int homeGoals) {
		this.homeGoals = homeGoals;
	}

	public int getVisitorGoals() {
		return visitorGoals;
	}

	public void setVisitorGoals(int visitorGoals) {
		this.visitorGoals = visitorGoals;
	}
    
    
    
}
