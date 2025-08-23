package com.qualtrics.digital;

import android.content.Context;
import android.content.Intent;
import com.google.gson.C19427e;
import java.io.Serializable;
import java.util.Map;

/* compiled from: CreativeJsonClasses.java */
/* loaded from: classes11.dex */
class EmbeddedFeedbackCreative extends Creative {
    EmbeddedFeedbackCreativeDefinition CreativeDefinition;

    @Override // com.qualtrics.digital.Creative
    public boolean display(Context context, String str, String str2, String str3, String str4, int i14, String str5, String str6, Map<String, String> map, boolean z14) {
        Intent intent = new Intent(context, (Class<?>) QualtricsEmbeddedFeedbackActivity.class);
        intent.putExtra("CREATIVE", new C19427e().m53917x(this));
        intent.putExtra("SURVEY_ID", str5);
        intent.putExtra("INTERCEPT_ID", str2);
        intent.putExtra("ACTION_SET_ID", str4);
        intent.putExtra("CREATIVE_ID", str3);
        intent.putExtra("BASE_URL", str6);
        intent.putExtra("EMBEDDED_DATA", (Serializable) map);
        context.startActivity(intent);
        return true;
    }

    @Override // com.qualtrics.digital.Creative
    public CreativeType getCreativeType() {
        return CreativeType.MobileEmbeddedFeedback;
    }
}
