package com.qualtrics.digital;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19435m;
import com.google.gson.InterfaceC19431i;
import com.google.gson.InterfaceC19432j;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

/* compiled from: Deserializers.java */
/* loaded from: classes11.dex */
class ExpressionDeserializer implements InterfaceC19432j<Expression> {
    private static final String CONJUNCTION = "Conjuction";
    private static final String COUNT_TYPE = "CountType";
    private static final String KEY = "Key";
    private static final String LEFT_OPERAND = "LeftOperand";
    private static final String OPERATOR = "Operator";
    private static final String PROPERTY_TYPE = "PropertyType";
    private static final String RIGHT_OPERAND = "RightOperand";
    private static final String SURVEY_ID = "SurveyID";
    private static final String TIME_TYPE = "TimeType";
    private static final String TIME_ZONE = "TimeZone";
    private static final String TYPE = "Type";

    private String getAsStringSafe(C19435m c19435m, String str) {
        if (c19435m.m53969H(str)) {
            return c19435m.m53965D(str).mo53949o();
        }
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.InterfaceC19432j
    public Expression deserialize(AbstractC19433k abstractC19433k, Type type, InterfaceC19431i interfaceC19431i) throws JsonParseException {
        C19435m c19435mM53956k;
        String asStringSafe;
        String asStringSafe2;
        String asStringSafe3;
        c19435mM53956k = abstractC19433k.m53956k();
        asStringSafe = getAsStringSafe(c19435mM53956k, OPERATOR);
        asStringSafe2 = getAsStringSafe(c19435mM53956k, TYPE);
        asStringSafe3 = getAsStringSafe(c19435mM53956k, CONJUNCTION);
        String lowerCase = c19435mM53956k.m53965D("LogicType").mo53949o().toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "mobiletimeonsite":
                return new DurationExpression(asStringSafe, asStringSafe2, asStringSafe3, getAsStringSafe(c19435mM53956k, RIGHT_OPERAND), getAsStringSafe(c19435mM53956k, TIME_TYPE));
            case "mobilecustomproperty":
                return new VariableExpression(asStringSafe, asStringSafe2, asStringSafe3, getAsStringSafe(c19435mM53956k, KEY), getAsStringSafe(c19435mM53956k, RIGHT_OPERAND), getAsStringSafe(c19435mM53956k, PROPERTY_TYPE));
            case "day":
                return new DayExpression(asStringSafe, asStringSafe2, asStringSafe3, getAsStringSafe(c19435mM53956k, LEFT_OPERAND), getAsStringSafe(c19435mM53956k, TIME_ZONE));
            case "date":
                return new DateExpression(asStringSafe, asStringSafe2, asStringSafe3, getAsStringSafe(c19435mM53956k, LEFT_OPERAND), getAsStringSafe(c19435mM53956k, TIME_ZONE));
            case "time":
                return new TimeExpression(asStringSafe, asStringSafe2, asStringSafe3, getAsStringSafe(c19435mM53956k, LEFT_OPERAND), getAsStringSafe(c19435mM53956k, TIME_ZONE));
            case "mobilepagecount":
                return new ViewCountExpression(asStringSafe, asStringSafe2, asStringSafe3, getAsStringSafe(c19435mM53956k, RIGHT_OPERAND), getAsStringSafe(c19435mM53956k, COUNT_TYPE));
            case "qualtricssurvey":
                return new QualtricsSurveyExpression(asStringSafe, asStringSafe2, asStringSafe3, getAsStringSafe(c19435mM53956k, SURVEY_ID));
            default:
                return null;
        }
    }
}
