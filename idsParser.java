// $ANTLR 3.5.2 ids.g 2025-09-08 11:23:59

import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class idsParser extends Parser {
	public static final String[] tokenNames = new String[] {
		"<invalid>", "<EOR>", "<DOWN>", "<UP>", "ID", "NUM", "WS", "';'", "'='"
	};
	public static final int EOF=-1;
	public static final int T__7=7;
	public static final int T__8=8;
	public static final int ID=4;
	public static final int NUM=5;
	public static final int WS=6;

	// delegates
	public Parser[] getDelegates() {
		return new Parser[] {};
	}

	// delegators


	public idsParser(TokenStream input) {
		this(input, new RecognizerSharedState());
	}
	public idsParser(TokenStream input, RecognizerSharedState state) {
		super(input, state);
	}

	@Override public String[] getTokenNames() { return idsParser.tokenNames; }
	@Override public String getGrammarFileName() { return "ids.g"; }



	// $ANTLR start "prog"
	// ids.g:4:1: prog : ( stat )+ ;
	public final void prog() throws RecognitionException {
		try {
			// ids.g:4:5: ( ( stat )+ )
			// ids.g:4:9: ( stat )+
			{
			// ids.g:4:9: ( stat )+
			int cnt1=0;
			loop1:
			while (true) {
				int alt1=2;
				int LA1_0 = input.LA(1);
				if ( (LA1_0==ID) ) {
					alt1=1;
				}

				switch (alt1) {
				case 1 :
					// ids.g:4:9: stat
					{
					pushFollow(FOLLOW_stat_in_prog12);
					stat();
					state._fsp--;

					}
					break;

				default :
					if ( cnt1 >= 1 ) break loop1;
					EarlyExitException eee = new EarlyExitException(1, input);
					throw eee;
				}
				cnt1++;
			}

			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "prog"



	// $ANTLR start "stat"
	// ids.g:5:1: stat : ID '=' NUM ';' ;
	public final void stat() throws RecognitionException {
		try {
			// ids.g:5:5: ( ID '=' NUM ';' )
			// ids.g:5:9: ID '=' NUM ';'
			{
			match(input,ID,FOLLOW_ID_in_stat22); 
			match(input,8,FOLLOW_8_in_stat24); 
			match(input,NUM,FOLLOW_NUM_in_stat26); 
			match(input,7,FOLLOW_7_in_stat28); 
			}

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "stat"

	// Delegated rules



	public static final BitSet FOLLOW_stat_in_prog12 = new BitSet(new long[]{0x0000000000000012L});
	public static final BitSet FOLLOW_ID_in_stat22 = new BitSet(new long[]{0x0000000000000100L});
	public static final BitSet FOLLOW_8_in_stat24 = new BitSet(new long[]{0x0000000000000020L});
	public static final BitSet FOLLOW_NUM_in_stat26 = new BitSet(new long[]{0x0000000000000080L});
	public static final BitSet FOLLOW_7_in_stat28 = new BitSet(new long[]{0x0000000000000002L});
}
