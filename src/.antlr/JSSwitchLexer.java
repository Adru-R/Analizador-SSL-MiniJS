// Generated from c:/Users/adrux/OneDrive/Documentos/Analizador SSL MiniJS/ssl-antlr-analizador/src/JSSwitch.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class JSSwitchLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		SWITCH=1, CASE=2, DEFAULT=3, OUTPUT=4, LPAREN=5, RPAREN=6, LBRACE=7, RBRACE=8, 
		COLON=9, SEMI=10, ASSIGN=11, StringLiteral=12, Number=13, Identifier=14, 
		WS=15, COMMENT=16;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"SWITCH", "CASE", "DEFAULT", "OUTPUT", "LPAREN", "RPAREN", "LBRACE", 
			"RBRACE", "COLON", "SEMI", "ASSIGN", "StringLiteral", "Number", "Identifier", 
			"WS", "COMMENT"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'switch'", "'case'", "'default'", "'output'", "'('", "')'", "'{'", 
			"'}'", "':'", "';'", "'='"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "SWITCH", "CASE", "DEFAULT", "OUTPUT", "LPAREN", "RPAREN", "LBRACE", 
			"RBRACE", "COLON", "SEMI", "ASSIGN", "StringLiteral", "Number", "Identifier", 
			"WS", "COMMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}


	public JSSwitchLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "JSSwitch.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u0010q\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b"+
		"\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002"+
		"\u000f\u0007\u000f\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001"+
		"\u0004\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0007\u0001"+
		"\u0007\u0001\b\u0001\b\u0001\t\u0001\t\u0001\n\u0001\n\u0001\u000b\u0001"+
		"\u000b\u0005\u000bM\b\u000b\n\u000b\f\u000bP\t\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\f\u0004\fU\b\f\u000b\f\f\fV\u0001\r\u0001\r\u0005\r[\b\r"+
		"\n\r\f\r^\t\r\u0001\u000e\u0004\u000ea\b\u000e\u000b\u000e\f\u000eb\u0001"+
		"\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0005"+
		"\u000fk\b\u000f\n\u000f\f\u000fn\t\u000f\u0001\u000f\u0001\u000f\u0000"+
		"\u0000\u0010\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b"+
		"\u0006\r\u0007\u000f\b\u0011\t\u0013\n\u0015\u000b\u0017\f\u0019\r\u001b"+
		"\u000e\u001d\u000f\u001f\u0010\u0001\u0000\u0006\u0001\u0000\"\"\u0001"+
		"\u000009\u0002\u0000AZaz\u0004\u000009AZ__az\u0003\u0000\t\n\r\r  \u0002"+
		"\u0000\n\n\r\ru\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003\u0001"+
		"\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000\u0000\u0007\u0001"+
		"\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b\u0001\u0000"+
		"\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001\u0000\u0000"+
		"\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013\u0001\u0000\u0000"+
		"\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017\u0001\u0000\u0000"+
		"\u0000\u0000\u0019\u0001\u0000\u0000\u0000\u0000\u001b\u0001\u0000\u0000"+
		"\u0000\u0000\u001d\u0001\u0000\u0000\u0000\u0000\u001f\u0001\u0000\u0000"+
		"\u0000\u0001!\u0001\u0000\u0000\u0000\u0003(\u0001\u0000\u0000\u0000\u0005"+
		"-\u0001\u0000\u0000\u0000\u00075\u0001\u0000\u0000\u0000\t<\u0001\u0000"+
		"\u0000\u0000\u000b>\u0001\u0000\u0000\u0000\r@\u0001\u0000\u0000\u0000"+
		"\u000fB\u0001\u0000\u0000\u0000\u0011D\u0001\u0000\u0000\u0000\u0013F"+
		"\u0001\u0000\u0000\u0000\u0015H\u0001\u0000\u0000\u0000\u0017J\u0001\u0000"+
		"\u0000\u0000\u0019T\u0001\u0000\u0000\u0000\u001bX\u0001\u0000\u0000\u0000"+
		"\u001d`\u0001\u0000\u0000\u0000\u001ff\u0001\u0000\u0000\u0000!\"\u0005"+
		"s\u0000\u0000\"#\u0005w\u0000\u0000#$\u0005i\u0000\u0000$%\u0005t\u0000"+
		"\u0000%&\u0005c\u0000\u0000&\'\u0005h\u0000\u0000\'\u0002\u0001\u0000"+
		"\u0000\u0000()\u0005c\u0000\u0000)*\u0005a\u0000\u0000*+\u0005s\u0000"+
		"\u0000+,\u0005e\u0000\u0000,\u0004\u0001\u0000\u0000\u0000-.\u0005d\u0000"+
		"\u0000./\u0005e\u0000\u0000/0\u0005f\u0000\u000001\u0005a\u0000\u0000"+
		"12\u0005u\u0000\u000023\u0005l\u0000\u000034\u0005t\u0000\u00004\u0006"+
		"\u0001\u0000\u0000\u000056\u0005o\u0000\u000067\u0005u\u0000\u000078\u0005"+
		"t\u0000\u000089\u0005p\u0000\u00009:\u0005u\u0000\u0000:;\u0005t\u0000"+
		"\u0000;\b\u0001\u0000\u0000\u0000<=\u0005(\u0000\u0000=\n\u0001\u0000"+
		"\u0000\u0000>?\u0005)\u0000\u0000?\f\u0001\u0000\u0000\u0000@A\u0005{"+
		"\u0000\u0000A\u000e\u0001\u0000\u0000\u0000BC\u0005}\u0000\u0000C\u0010"+
		"\u0001\u0000\u0000\u0000DE\u0005:\u0000\u0000E\u0012\u0001\u0000\u0000"+
		"\u0000FG\u0005;\u0000\u0000G\u0014\u0001\u0000\u0000\u0000HI\u0005=\u0000"+
		"\u0000I\u0016\u0001\u0000\u0000\u0000JN\u0005\"\u0000\u0000KM\b\u0000"+
		"\u0000\u0000LK\u0001\u0000\u0000\u0000MP\u0001\u0000\u0000\u0000NL\u0001"+
		"\u0000\u0000\u0000NO\u0001\u0000\u0000\u0000OQ\u0001\u0000\u0000\u0000"+
		"PN\u0001\u0000\u0000\u0000QR\u0005\"\u0000\u0000R\u0018\u0001\u0000\u0000"+
		"\u0000SU\u0007\u0001\u0000\u0000TS\u0001\u0000\u0000\u0000UV\u0001\u0000"+
		"\u0000\u0000VT\u0001\u0000\u0000\u0000VW\u0001\u0000\u0000\u0000W\u001a"+
		"\u0001\u0000\u0000\u0000X\\\u0007\u0002\u0000\u0000Y[\u0007\u0003\u0000"+
		"\u0000ZY\u0001\u0000\u0000\u0000[^\u0001\u0000\u0000\u0000\\Z\u0001\u0000"+
		"\u0000\u0000\\]\u0001\u0000\u0000\u0000]\u001c\u0001\u0000\u0000\u0000"+
		"^\\\u0001\u0000\u0000\u0000_a\u0007\u0004\u0000\u0000`_\u0001\u0000\u0000"+
		"\u0000ab\u0001\u0000\u0000\u0000b`\u0001\u0000\u0000\u0000bc\u0001\u0000"+
		"\u0000\u0000cd\u0001\u0000\u0000\u0000de\u0006\u000e\u0000\u0000e\u001e"+
		"\u0001\u0000\u0000\u0000fg\u0005/\u0000\u0000gh\u0005/\u0000\u0000hl\u0001"+
		"\u0000\u0000\u0000ik\b\u0005\u0000\u0000ji\u0001\u0000\u0000\u0000kn\u0001"+
		"\u0000\u0000\u0000lj\u0001\u0000\u0000\u0000lm\u0001\u0000\u0000\u0000"+
		"mo\u0001\u0000\u0000\u0000nl\u0001\u0000\u0000\u0000op\u0006\u000f\u0000"+
		"\u0000p \u0001\u0000\u0000\u0000\u0006\u0000NV\\bl\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}