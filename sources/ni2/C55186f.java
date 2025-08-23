package ni2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.uh1;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p307i2.C33520k;
import p497oy.Badge;
import p497oy.LodgingEnrichedMessage;
import qr1.C62959d;
import qr1.C62963h;
import qr1.C62974s;

/* compiled from: LodgingEnrichedMessageData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\n\u001a\u00020\t*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\u0010\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Loy/n7;", "Lmd0/uh1;", "iconSize", "", TextElement.JSON_PROPERTY_TEXT_SIZE, "Li2/j;", "textAlign", "Lmd3/a;", "textStyleOverride", "Lni2/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loy/n7;Lmd0/uh1;Ljava/lang/String;ILmd3/a;)Lni2/e;", "state", "size", "Li2/k;", "textDecoration", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;ILi2/k;)Lmd3/a;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ni2.f */
/* loaded from: classes18.dex */
public final class C55186f {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0062  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final md3.AbstractC52073a m171757a(java.lang.String r2, @org.jetbrains.annotations.NotNull java.lang.String r3, int r4, @org.jetbrains.annotations.NotNull p307i2.C33520k r5) {
        /*
            java.lang.String r0 = "size"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "textDecoration"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "EMPHASIS"
            boolean r1 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r0)
            if (r1 == 0) goto L14
            java.lang.String r3 = "300"
        L14:
            java.lang.String r1 = "STRONG"
            boolean r1 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r1)
            if (r1 != 0) goto L26
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r0)
            if (r0 == 0) goto L23
            goto L26
        L23:
            md3.d r0 = md3.EnumC52076d.f208148e
            goto L28
        L26:
            md3.d r0 = md3.EnumC52076d.f208150g
        L28:
            if (r2 == 0) goto L62
            int r1 = r2.hashCode()
            switch(r1) {
                case 1076711462: goto L56;
                case 1530431993: goto L4a;
                case 1632225284: goto L3e;
                case 2105384084: goto L32;
                default: goto L31;
            }
        L31:
            goto L62
        L32:
            java.lang.String r1 = "HIGHLIGHT"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L3b
            goto L62
        L3b:
            md3.c r2 = md3.EnumC52075c.f208136g
            goto L64
        L3e:
            java.lang.String r1 = "AGGRESSIVE"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L47
            goto L62
        L47:
            md3.c r2 = md3.EnumC52075c.f208137h
            goto L64
        L4a:
            java.lang.String r1 = "POSITIVE"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L53
            goto L62
        L53:
            md3.c r2 = md3.EnumC52075c.f208136g
            goto L64
        L56:
            java.lang.String r1 = "LOYALTY"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L5f
            goto L62
        L5f:
            md3.c r2 = md3.EnumC52075c.f208138i
            goto L64
        L62:
            md3.c r2 = md3.EnumC52075c.f208134e
        L64:
            md3.a r2 = qq1.C62921f0.m195867a(r3, r0, r2, r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ni2.C55186f.m171757a(java.lang.String, java.lang.String, int, i2.k):md3.a");
    }

    /* renamed from: b */
    public static /* synthetic */ AbstractC52073a m171758b(String str, String str2, int i14, C33520k c33520k, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = null;
        }
        if ((i15 & 2) != 0) {
            str2 = "200";
        }
        if ((i15 & 4) != 0) {
            i14 = C33519j.INSTANCE.m99530f();
        }
        if ((i15 & 8) != 0) {
            c33520k = C33520k.INSTANCE.m99540c();
        }
        return m171757a(str, str2, i14, c33520k);
    }

    @NotNull
    /* renamed from: c */
    public static final LodgingEnrichedMessageData m171759c(@NotNull LodgingEnrichedMessage toLodgingEnrichedMessageData, uh1 uh1Var, @NotNull String textSize, int i14, AbstractC52073a abstractC52073a) {
        Icon icon;
        Intrinsics.checkNotNullParameter(toLodgingEnrichedMessageData, "$this$toLodgingEnrichedMessageData");
        Intrinsics.checkNotNullParameter(textSize, "textSize");
        String value = toLodgingEnrichedMessageData.getValue();
        LodgingEnrichedMessage.Icon icon2 = toLodgingEnrichedMessageData.getIcon();
        C62959d c62959dM195969j = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : C62963h.m195969j(icon, uh1Var, null, 2, null);
        String accessibilityLabel = toLodgingEnrichedMessageData.getAccessibilityLabel();
        if (accessibilityLabel == null) {
            accessibilityLabel = "";
        }
        String str = accessibilityLabel;
        LodgingEnrichedMessage.Badge badge = toLodgingEnrichedMessageData.getBadge();
        Badge badge2 = badge != null ? badge.getBadge() : null;
        AbstractC52073a abstractC52073aM171758b = abstractC52073a == null ? m171758b(toLodgingEnrichedMessageData.getState(), textSize, i14, null, 8, null) : abstractC52073a;
        LodgingEnrichedMessage.Mark mark = toLodgingEnrichedMessageData.getMark();
        return new LodgingEnrichedMessageData(value, null, c62959dM195969j, str, badge2, mark != null ? C62974s.m196000k(mark, uh1Var) : null, abstractC52073aM171758b, 2, null);
    }

    /* renamed from: d */
    public static /* synthetic */ LodgingEnrichedMessageData m171760d(LodgingEnrichedMessage lodgingEnrichedMessage, uh1 uh1Var, String str, int i14, AbstractC52073a abstractC52073a, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            uh1Var = null;
        }
        if ((i15 & 2) != 0) {
            str = "200";
        }
        if ((i15 & 4) != 0) {
            i14 = C33519j.INSTANCE.m99530f();
        }
        if ((i15 & 8) != 0) {
            abstractC52073a = null;
        }
        return m171759c(lodgingEnrichedMessage, uh1Var, str, i14, abstractC52073a);
    }
}
