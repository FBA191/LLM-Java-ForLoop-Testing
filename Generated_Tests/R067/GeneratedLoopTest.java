package com.google.javascript.rhino;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testEmptyString() {
        assertFalse(TokenStream.isJSIdentifier(""));
    }

    public void testSingleCharacterNotJavaIdentifierStart() {
        assertFalse(TokenStream.isJSIdentifier("_"));
    }

    public void testSingleCharacterJavaIdentifierStart() {
        assertTrue(TokenStream.isJSIdentifier("a"));
    }

    public void testTwoCharactersFirstNotJavaIdentifierPart() {
        assertFalse(TokenStream.isJSIdentifier("a_"));
    }

    public void testTwoCharactersFirstJavaIdentifierPartSecondNot() {
        assertFalse(TokenStream.isJSIdentifier("a1"));
    }

    public void testTwoCharactersBothJavaIdentifierPart() {
        assertTrue(TokenStream.isJSIdentifier("ab"));
    }

    public void testMultipleCharactersAllJavaIdentifierPart() {
        assertTrue(TokenStream.isJSIdentifier("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789_$"));
    }

    public void testMultipleCharactersFirstNotJavaIdentifierStart() {
        assertFalse(TokenStream.isJSIdentifier("_abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789_$"));
    }

    public void testMultipleCharactersFirstJavaIdentifierStartLastNot() {
        assertFalse(TokenStream.isJSIdentifier("a_abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789_$"));
    }

    public void testMultipleCharactersAllJavaIdentifierPartExceptFirst() {
        assertFalse(TokenStream.isJSIdentifier("1abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789_$"));
    }

    public void testMultipleCharactersAllJavaIdentifierPartExceptLast() {
        assertFalse(TokenStream.isJSIdentifier("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789_$1"));
    }

    public void testMultipleCharactersAllJavaIdentifierPartExceptFirstAndLast() {
        assertFalse(TokenStream.isJSIdentifier("1abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789_$1"));
    }

    public void testMultipleCharactersAllJavaIdentifierPartExceptFirstAndLastWithUnderscore() {
        assertTrue(TokenStream.isJSIdentifier("1_a_b_c_d_e_f_g_h_i_j_k_l_m_n_o_p_q_r_s_t_u_v_w_x_y_z_A_B_C_D_E_F_G_H_I_J_K_L_M_N_O_P_Q_R_S_T_U_V_W_X_Y_Z_0_1_2_3_4_5_6_7_8_9_$1"));
    }
}
