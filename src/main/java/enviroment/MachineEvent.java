package enviroment;

public class MachineEvent {
	public static enum Kind {
		WARNING,
		ERROR
	};
	public final Kind kind;
	public final String title;
	public final String message;

	public MachineEvent(Kind kind, String message, String title) {
		this.kind = kind;
		this.message = message;
		this.title = title;
	}
}
