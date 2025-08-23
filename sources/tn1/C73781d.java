package tn1;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.List;
import jm1.EnumC37216d;
import jm1.EnumC37260o0;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.sf2;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p740xh.MessageModuleData;
import tz2.InterfaceC74590v;

/* compiled from: MessageModuleTracking.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aK\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001aO\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ltn1/c;", "event", "", "checkoutSessionId", "componentElementText", "actionLocation", "Ltn1/b;", "messageModuleAnalyticsPayload", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/eg/clickstream/schema_v5/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltn1/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ltn1/b;Lmd0/xx1;)Lcom/eg/clickstream/schema_v5/Event;", TextNodeElement.JSON_PROPERTY_TEXT, "Ltz2/v;", "tracking", "Lmd0/sf2;", "type", "", "d", "(Ljava/lang/String;Ljava/lang/String;Ltz2/v;Lmd0/sf2;Lmd0/xx1;)V", "Lxh/v;", "data", "Ljm1/d;", "signal", "Ljm1/o0;", "origin", "reasonUrn", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lxh/v;Ljava/lang/String;Ltz2/v;Ljm1/d;Ljm1/o0;Lmd0/xx1;Ljava/lang/String;)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tn1.d */
/* loaded from: classes18.dex */
public final class C73781d {

    /* compiled from: MessageModuleTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tn1.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f298118a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f298119b;

        static {
            int[] iArr = new int[EnumC73780c.values().length];
            try {
                iArr[EnumC73780c.f298110d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC73780c.f298111e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC73780c.f298112f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC73780c.f298113g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC73780c.f298114h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC73780c.f298115i.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f298118a = iArr;
            int[] iArr2 = new int[sf2.values().length];
            try {
                iArr2[sf2.f200747g.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[sf2.f200757q.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f298119b = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0179  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.p063eg.clickstream.schema_v5.Event m232620a(@org.jetbrains.annotations.NotNull tn1.EnumC73780c r20, @org.jetbrains.annotations.NotNull java.lang.String r21, java.lang.String r22, java.lang.String r23, tn1.MessageModuleAnalyticsPayload r24, @org.jetbrains.annotations.NotNull md0.xx1 r25) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tn1.C73781d.m232620a(tn1.c, java.lang.String, java.lang.String, java.lang.String, tn1.b, md0.xx1):com.eg.clickstream.schema_v5.Event");
    }

    /* renamed from: b */
    public static /* synthetic */ Event m232621b(EnumC73780c enumC73780c, String str, String str2, String str3, MessageModuleAnalyticsPayload messageModuleAnalyticsPayload, xx1 xx1Var, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str2 = null;
        }
        if ((i14 & 8) != 0) {
            str3 = null;
        }
        if ((i14 & 16) != 0) {
            messageModuleAnalyticsPayload = null;
        }
        return m232620a(enumC73780c, str, str2, str3, messageModuleAnalyticsPayload, xx1Var);
    }

    /* renamed from: c */
    public static final void m232622c(@NotNull MessageModuleData data, @NotNull String checkoutSessionId, @NotNull InterfaceC74590v tracking, EnumC37216d enumC37216d, @NotNull EnumC37260o0 origin, @NotNull xx1 lineOfBusiness, String str) {
        MessageModuleData.Body body;
        List<MessageModuleData.Item1> listM261908a;
        MessageModuleData.Item1 item1;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        if (data.getType() == sf2.f200757q) {
            String strName = lineOfBusiness.name();
            EnumC73780c enumC73780c = EnumC73780c.f298113g;
            String strValueOf = String.valueOf(data.getTitle());
            List<MessageModuleData.Body> listM261900a = data.m261900a();
            InterfaceC74590v.a.m234671e(tracking, m232621b(enumC73780c, checkoutSessionId, null, null, new MessageModuleAnalyticsPayload(C41062e.m123518e(new MessageError(strValueOf, str, (listM261900a == null || (body = (MessageModuleData.Body) CollectionsKt.firstOrNull(listM261900a)) == null || (listM261908a = body.m261908a()) == null || (item1 = (MessageModuleData.Item1) CollectionsKt.firstOrNull(listM261908a)) == null) ? null : item1.getText())), null, 2, null), lineOfBusiness, 12, null), strName, null, 4, null);
            return;
        }
        if (data.getType() == sf2.f200747g) {
            if (enumC37216d == null) {
                InterfaceC74590v.a.m234671e(tracking, m232621b(EnumC73780c.f298110d, checkoutSessionId, null, null, null, lineOfBusiness, 28, null), lineOfBusiness.name(), null, 4, null);
            } else if (enumC37216d == EnumC37216d.f143028n || enumC37216d == EnumC37216d.f143029o) {
                InterfaceC74590v.a.m234671e(tracking, m232621b(EnumC73780c.f298115i, checkoutSessionId, null, "message_module_price_change", new MessageModuleAnalyticsPayload(null, new MessagePriceChange(origin.toString(), enumC37216d.toString()), 1, null), lineOfBusiness, 4, null), lineOfBusiness.name(), null, 4, null);
            }
        }
    }

    /* renamed from: d */
    public static final void m232623d(@NotNull String text, @NotNull String checkoutSessionId, @NotNull InterfaceC74590v tracking, @NotNull sf2 type, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        int i14 = a.f298119b[type.ordinal()];
        if (i14 == 1) {
            InterfaceC74590v.a.m234671e(tracking, m232621b(EnumC73780c.f298111e, checkoutSessionId, text, null, null, lineOfBusiness, 24, null), lineOfBusiness.name(), null, 4, null);
        } else {
            if (i14 != 2) {
                return;
            }
            InterfaceC74590v.a.m234671e(tracking, m232621b(EnumC73780c.f298114h, checkoutSessionId, text, "error_message", null, lineOfBusiness, 16, null), lineOfBusiness.name(), null, 4, null);
        }
    }
}
