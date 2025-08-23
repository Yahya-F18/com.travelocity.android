package com.qualtrics.digital;

import com.google.gson.C19435m;
import retrofit2.Response;

/* loaded from: classes11.dex */
public class DecoderUtils {
    public static String getCreativeType(Response<C19435m> response) {
        C19435m c19435mBody = response.body();
        C19435m c19435mM53967F = c19435mBody.m53967F("CreativeDefinition");
        if (c19435mM53967F == null || c19435mM53967F.m53965D("Type") == null) {
            return null;
        }
        return c19435mBody.m53967F("CreativeDefinition").m53965D("Type").mo53949o();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.qualtrics.digital.Creative getDecodedCreativeDefinition(retrofit2.Response<com.google.gson.C19435m> r7) {
        /*
            com.google.gson.e r0 = new com.google.gson.e
            r0.<init>()
            r1 = 0
            if (r7 == 0) goto L79
            java.lang.Object r2 = r7.body()
            if (r2 != 0) goto L10
            goto L79
        L10:
            java.lang.Object r2 = r7.body()
            com.google.gson.m r2 = (com.google.gson.C19435m) r2
            java.lang.String r7 = getCreativeType(r7)
            if (r7 != 0) goto L1d
            return r1
        L1d:
            int r3 = r7.hashCode()     // Catch: com.google.gson.JsonSyntaxException -> L74
            r4 = -1037615855(0xffffffffc2273d11, float:-41.809635)
            r5 = 2
            r6 = 1
            if (r3 == r4) goto L47
            r4 = -555333939(0xffffffffdee646cd, float:-8.2965876E18)
            if (r3 == r4) goto L3d
            r4 = 427650979(0x197d6fa3, float:1.3102338E-23)
            if (r3 == r4) goto L33
            goto L51
        L33:
            java.lang.String r3 = "MobilePopOver"
            boolean r7 = r7.equals(r3)     // Catch: com.google.gson.JsonSyntaxException -> L74
            if (r7 == 0) goto L51
            r7 = r6
            goto L52
        L3d:
            java.lang.String r3 = "MobileNotification"
            boolean r7 = r7.equals(r3)     // Catch: com.google.gson.JsonSyntaxException -> L74
            if (r7 == 0) goto L51
            r7 = 0
            goto L52
        L47:
            java.lang.String r3 = "MobileEmbeddedFeedback"
            boolean r7 = r7.equals(r3)     // Catch: com.google.gson.JsonSyntaxException -> L74
            if (r7 == 0) goto L51
            r7 = r5
            goto L52
        L51:
            r7 = -1
        L52:
            if (r7 == 0) goto L6b
            if (r7 == r6) goto L62
            if (r7 == r5) goto L59
            return r1
        L59:
            java.lang.Class<com.qualtrics.digital.EmbeddedFeedbackCreative> r7 = com.qualtrics.digital.EmbeddedFeedbackCreative.class
            java.lang.Object r7 = r0.m53901g(r2, r7)     // Catch: com.google.gson.JsonSyntaxException -> L74
            com.qualtrics.digital.Creative r7 = (com.qualtrics.digital.Creative) r7     // Catch: com.google.gson.JsonSyntaxException -> L74
            return r7
        L62:
            java.lang.Class<com.qualtrics.digital.PopOverCreative> r7 = com.qualtrics.digital.PopOverCreative.class
            java.lang.Object r7 = r0.m53901g(r2, r7)     // Catch: com.google.gson.JsonSyntaxException -> L74
            com.qualtrics.digital.Creative r7 = (com.qualtrics.digital.Creative) r7     // Catch: com.google.gson.JsonSyntaxException -> L74
            return r7
        L6b:
            java.lang.Class<com.qualtrics.digital.NotificationCreative> r7 = com.qualtrics.digital.NotificationCreative.class
            java.lang.Object r7 = r0.m53901g(r2, r7)     // Catch: com.google.gson.JsonSyntaxException -> L74
            com.qualtrics.digital.Creative r7 = (com.qualtrics.digital.Creative) r7     // Catch: com.google.gson.JsonSyntaxException -> L74
            return r7
        L74:
            java.lang.String r7 = "Error decoding creative"
            com.qualtrics.digital.QualtricsLog.logError(r7)
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.DecoderUtils.getDecodedCreativeDefinition(retrofit2.Response):com.qualtrics.digital.Creative");
    }
}
