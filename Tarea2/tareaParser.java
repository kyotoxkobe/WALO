// $ANTLR 3.5.2 tarea.g 2025-09-10 11:15:58

import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class tareaParser extends Parser {
	public static final String[] tokenNames = new String[] {
		"<invalid>", "<EOR>", "<DOWN>", "<UP>", "CFLOAT", "CINT", "ID", "WS", 
		"'('", "')'", "'*'", "'+'", "'-'", "';'", "'='"
	};
	public static final int EOF=-1;
	public static final int T__8=8;
	public static final int T__9=9;
	public static final int T__10=10;
	public static final int T__11=11;
	public static final int T__12=12;
	public static final int T__13=13;
	public static final int T__14=14;
	public static final int CFLOAT=4;
	public static final int CINT=5;
	public static final int ID=6;
	public static final int WS=7;

	// delegates
	public Parser[] getDelegates() {
		return new Parser[] {};
	}

	// delegators


	public tareaParser(TokenStream input) {
		this(input, new RecognizerSharedState());
	}
	public tareaParser(TokenStream input, RecognizerSharedState state) {
		super(input, state);
	}

	@Override public String[] getTokenNames() { return tareaParser.tokenNames; }
	@Override public String getGrammarFileName() { return "tarea.g"; }


	        java.util.Set<String> identificadores = new java.util.HashSet<String>();
	        
	        public void contar(String id){
	            identificadores.add(id);
	        }
	        public void totalIds(){
	            System.out.println("Hemos encontrado el todal de: " + identificadores.size());
	        }
	    


	// $ANTLR start "oracion"
	// tarea.g:13:5: oracion : ( asignacion )+ ;
	public final void oracion() throws RecognitionException {
		try {
			// tarea.g:13:16: ( ( asignacion )+ )
			// tarea.g:13:18: ( asignacion )+
			{
			// tarea.g:13:18: ( asignacion )+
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
					// tarea.g:13:18: asignacion
					{
					pushFollow(FOLLOW_asignacion_in_oracion28);
					asignacion();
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

			totalIds();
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
	// $ANTLR end "oracion"



	// $ANTLR start "asignacion"
	// tarea.g:14:5: asignacion : ID '=' expresion ';' ;
	public final void asignacion() throws RecognitionException {
		Token ID1=null;

		try {
			// tarea.g:14:16: ( ID '=' expresion ';' )
			// tarea.g:14:18: ID '=' expresion ';'
			{
			ID1=(Token)match(input,ID,FOLLOW_ID_in_asignacion64); 
			contar((ID1!=null?ID1.getText():null));
			match(input,14,FOLLOW_14_in_asignacion68); 
			pushFollow(FOLLOW_expresion_in_asignacion70);
			expresion();
			state._fsp--;

			match(input,13,FOLLOW_13_in_asignacion72); 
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
	// $ANTLR end "asignacion"



	// $ANTLR start "expresion"
	// tarea.g:15:5: expresion : multExpr ( ( '+' | '-' ) multExpr )* ;
	public final void expresion() throws RecognitionException {
		try {
			// tarea.g:15:16: ( multExpr ( ( '+' | '-' ) multExpr )* )
			// tarea.g:15:18: multExpr ( ( '+' | '-' ) multExpr )*
			{
			pushFollow(FOLLOW_multExpr_in_expresion85);
			multExpr();
			state._fsp--;

			// tarea.g:15:27: ( ( '+' | '-' ) multExpr )*
			loop2:
			while (true) {
				int alt2=2;
				int LA2_0 = input.LA(1);
				if ( ((LA2_0 >= 11 && LA2_0 <= 12)) ) {
					alt2=1;
				}

				switch (alt2) {
				case 1 :
					// tarea.g:15:28: ( '+' | '-' ) multExpr
					{
					if ( (input.LA(1) >= 11 && input.LA(1) <= 12) ) {
						input.consume();
						state.errorRecovery=false;
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						throw mse;
					}
					pushFollow(FOLLOW_multExpr_in_expresion96);
					multExpr();
					state._fsp--;

					}
					break;

				default :
					break loop2;
				}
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
	// $ANTLR end "expresion"



	// $ANTLR start "multExpr"
	// tarea.g:16:5: multExpr : atomo ( '*' atomo )* ;
	public final void multExpr() throws RecognitionException {
		try {
			// tarea.g:16:16: ( atomo ( '*' atomo )* )
			// tarea.g:16:18: atomo ( '*' atomo )*
			{
			pushFollow(FOLLOW_atomo_in_multExpr113);
			atomo();
			state._fsp--;

			// tarea.g:16:24: ( '*' atomo )*
			loop3:
			while (true) {
				int alt3=2;
				int LA3_0 = input.LA(1);
				if ( (LA3_0==10) ) {
					alt3=1;
				}

				switch (alt3) {
				case 1 :
					// tarea.g:16:25: '*' atomo
					{
					match(input,10,FOLLOW_10_in_multExpr116); 
					pushFollow(FOLLOW_atomo_in_multExpr118);
					atomo();
					state._fsp--;

					}
					break;

				default :
					break loop3;
				}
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
	// $ANTLR end "multExpr"



	// $ANTLR start "atomo"
	// tarea.g:17:5: atomo : ( CINT | CFLOAT | ID | '(' expresion ')' );
	public final void atomo() throws RecognitionException {
		Token ID2=null;

		try {
			// tarea.g:17:16: ( CINT | CFLOAT | ID | '(' expresion ')' )
			int alt4=4;
			switch ( input.LA(1) ) {
			case CINT:
				{
				alt4=1;
				}
				break;
			case CFLOAT:
				{
				alt4=2;
				}
				break;
			case ID:
				{
				alt4=3;
				}
				break;
			case 8:
				{
				alt4=4;
				}
				break;
			default:
				NoViableAltException nvae =
					new NoViableAltException("", 4, 0, input);
				throw nvae;
			}
			switch (alt4) {
				case 1 :
					// tarea.g:17:18: CINT
					{
					match(input,CINT,FOLLOW_CINT_in_atomo158); 
					}
					break;
				case 2 :
					// tarea.g:18:18: CFLOAT
					{
					match(input,CFLOAT,FOLLOW_CFLOAT_in_atomo177); 
					}
					break;
				case 3 :
					// tarea.g:19:18: ID
					{
					ID2=(Token)match(input,ID,FOLLOW_ID_in_atomo196); 
					contar((ID2!=null?ID2.getText():null));
					}
					break;
				case 4 :
					// tarea.g:20:18: '(' expresion ')'
					{
					match(input,8,FOLLOW_8_in_atomo217); 
					pushFollow(FOLLOW_expresion_in_atomo219);
					expresion();
					state._fsp--;

					match(input,9,FOLLOW_9_in_atomo221); 
					}
					break;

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
	// $ANTLR end "atomo"

	// Delegated rules



	public static final BitSet FOLLOW_asignacion_in_oracion28 = new BitSet(new long[]{0x0000000000000042L});
	public static final BitSet FOLLOW_ID_in_asignacion64 = new BitSet(new long[]{0x0000000000004000L});
	public static final BitSet FOLLOW_14_in_asignacion68 = new BitSet(new long[]{0x0000000000000170L});
	public static final BitSet FOLLOW_expresion_in_asignacion70 = new BitSet(new long[]{0x0000000000002000L});
	public static final BitSet FOLLOW_13_in_asignacion72 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_multExpr_in_expresion85 = new BitSet(new long[]{0x0000000000001802L});
	public static final BitSet FOLLOW_set_in_expresion88 = new BitSet(new long[]{0x0000000000000170L});
	public static final BitSet FOLLOW_multExpr_in_expresion96 = new BitSet(new long[]{0x0000000000001802L});
	public static final BitSet FOLLOW_atomo_in_multExpr113 = new BitSet(new long[]{0x0000000000000402L});
	public static final BitSet FOLLOW_10_in_multExpr116 = new BitSet(new long[]{0x0000000000000170L});
	public static final BitSet FOLLOW_atomo_in_multExpr118 = new BitSet(new long[]{0x0000000000000402L});
	public static final BitSet FOLLOW_CINT_in_atomo158 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_CFLOAT_in_atomo177 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_ID_in_atomo196 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_8_in_atomo217 = new BitSet(new long[]{0x0000000000000170L});
	public static final BitSet FOLLOW_expresion_in_atomo219 = new BitSet(new long[]{0x0000000000000200L});
	public static final BitSet FOLLOW_9_in_atomo221 = new BitSet(new long[]{0x0000000000000002L});
}
