package androidx.constraintlayout.compose;

import androidx.constraintlayout.core.parser.CLParsingException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p593s2.C67052a;
import p593s2.C67054c;
import p593s2.C67055d;
import p593s2.C67056e;
import p593s2.C67057f;
import p593s2.C67058g;
import p593s2.C67059h;
import p608t2.C71362a;
import p608t2.C71363b;
import p608t2.C71366e;
import p629u2.C74666c;
import p629u2.C74669f;
import p629u2.InterfaceC74668e;

/* compiled from: ConstraintSetParser.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0014\u0010\f\u001a'\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0015\u0010\f\u001a/\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a'\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a/\u0010\"\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\u001a'\u0010%\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020 H\u0000¢\u0006\u0004\b%\u0010&\u001a/\u0010'\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020 H\u0000¢\u0006\u0004\b'\u0010(\u001a'\u0010,\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020 2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0000H\u0002¢\u0006\u0004\b,\u0010-\u001a7\u0010.\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020 2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0000H\u0002¢\u0006\u0004\b.\u0010/\u001a\u0017\u00102\u001a\u0002012\u0006\u00100\u001a\u00020\u0000H\u0002¢\u0006\u0004\b2\u00103\u001a'\u00104\u001a\u0002012\u0006\u0010\u0013\u001a\u00020 2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b4\u00105\u001a\u0019\u00107\u001a\u0004\u0018\u00010\u00162\u0006\u00106\u001a\u00020\u0000H\u0002¢\u0006\u0004\b7\u00108\u001a\u0019\u00109\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0013\u001a\u00020 H\u0000¢\u0006\u0004\b9\u0010:¨\u0006;"}, m122960d2 = {"", "content", "Landroidx/constraintlayout/compose/n0;", "state", "Landroidx/constraintlayout/compose/k0;", "layoutVariables", "", "n", "(Ljava/lang/String;Landroidx/constraintlayout/compose/n0;Landroidx/constraintlayout/compose/k0;)V", "", TypeaheadConstants.RESPONSE_FORMAT, "o", "(Landroidx/constraintlayout/compose/n0;Landroidx/constraintlayout/compose/k0;Ljava/lang/Object;)V", "Ljava/util/ArrayList;", "Landroidx/constraintlayout/compose/v;", "Lkotlin/collections/ArrayList;", "list", "g", "(Ljava/lang/String;Ljava/util/ArrayList;)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "m", "j", "", ListElement.JSON_PROPERTY_ORIENTATION, "margins", "Ls2/a;", "helper", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroidx/constraintlayout/compose/n0;Landroidx/constraintlayout/compose/k0;Ls2/a;)V", "k", "(ILandroidx/constraintlayout/compose/n0;Ls2/a;)V", "guidelineId", "Ls2/f;", Navigation.CAR_SEARCH_PARAMS, "l", "(ILandroidx/constraintlayout/compose/n0;Ljava/lang/String;Ls2/f;)V", "elementName", "b", "(Landroidx/constraintlayout/compose/n0;Ljava/lang/String;Ls2/f;)V", "p", "(Landroidx/constraintlayout/compose/n0;Landroidx/constraintlayout/compose/k0;Ljava/lang/String;Ls2/f;)V", "Lt2/a;", "reference", "constraintName", PhoneLaunchActivity.TAG, "(Ls2/f;Lt2/a;Ljava/lang/String;)V", "e", "(Landroidx/constraintlayout/compose/n0;Landroidx/constraintlayout/compose/k0;Ls2/f;Lt2/a;Ljava/lang/String;)V", "dimensionString", "Lt2/b;", "i", "(Ljava/lang/String;)Lt2/b;", "h", "(Ls2/f;Ljava/lang/String;Landroidx/constraintlayout/compose/n0;)Lt2/b;", "value", "d", "(Ljava/lang/String;)Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls2/f;)Ljava/lang/String;", "compose_release"}, m122961k = 2, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.q */
/* loaded from: classes.dex */
public final class C3682q {
    /* renamed from: a */
    public static final String m15754a(@NotNull C67057f element) {
        Intrinsics.checkNotNullParameter(element, "element");
        ArrayList<String> arrayListM210225N = element.m210225N();
        if (arrayListM210225N == null) {
            return null;
        }
        Iterator<Integer> it = C41123b.m123966D(0, arrayListM210225N.size()).iterator();
        while (it.hasNext()) {
            if (arrayListM210225N.get(((IntIterator) it).nextInt()).equals("type")) {
                return element.m210221J("type");
            }
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: b */
    public static final void m15755b(@NotNull C3677n0 state, @NotNull String elementName, @NotNull C67057f element) {
        C67052a c67052aM210213A;
        int size;
        String strM210221J;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        Intrinsics.checkNotNullParameter(element, "element");
        C74666c c74666cM223232b = state.m223232b(elementName, C71366e.d.END);
        ArrayList<String> arrayListM210225N = element.m210225N();
        if (arrayListM210225N == null) {
            return;
        }
        Iterator<Integer> it = C41123b.m123966D(0, arrayListM210225N.size()).iterator();
        while (it.hasNext()) {
            String str = arrayListM210225N.get(((IntIterator) it).nextInt());
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1081309778) {
                    if (iHashCode != -962590849) {
                        if (iHashCode == -567445985 && str.equals("contains") && (c67052aM210213A = element.m210213A(str)) != null && (size = c67052aM210213A.size()) > 0) {
                            int i14 = 0;
                            while (true) {
                                int i15 = i14 + 1;
                                c74666cM223232b.m223229q0(state.m223233c(c67052aM210213A.m210227v(i14).m210230b()));
                                if (i15 >= size) {
                                    break;
                                } else {
                                    i14 = i15;
                                }
                            }
                        }
                    } else if (str.equals(LayoutFlexElement.JSON_PROPERTY_DIRECTION) && (strM210221J = element.m210221J(str)) != null) {
                        switch (strM210221J.hashCode()) {
                            case -1383228885:
                                if (!strM210221J.equals("bottom")) {
                                    break;
                                } else {
                                    c74666cM223232b.m234847s0(C71366e.d.BOTTOM);
                                    break;
                                }
                            case 100571:
                                if (!strM210221J.equals("end")) {
                                    break;
                                } else {
                                    c74666cM223232b.m234847s0(C71366e.d.END);
                                    break;
                                }
                            case 115029:
                                if (!strM210221J.equals("top")) {
                                    break;
                                } else {
                                    c74666cM223232b.m234847s0(C71366e.d.TOP);
                                    break;
                                }
                            case 3317767:
                                if (!strM210221J.equals("left")) {
                                    break;
                                } else {
                                    c74666cM223232b.m234847s0(C71366e.d.LEFT);
                                    break;
                                }
                            case 108511772:
                                if (!strM210221J.equals("right")) {
                                    break;
                                } else {
                                    c74666cM223232b.m234847s0(C71366e.d.RIGHT);
                                    break;
                                }
                            case 109757538:
                                if (!strM210221J.equals("start")) {
                                    break;
                                } else {
                                    c74666cM223232b.m234847s0(C71366e.d.START);
                                    break;
                                }
                        }
                    }
                } else if (str.equals(SpacingElement.JSON_PROPERTY_MARGIN)) {
                    float fM210216D = element.m210216D(str);
                    if (!Float.isNaN(fM210216D)) {
                        c74666cM223232b.mo223149H((int) fM210216D);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b7  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m15756c(int r7, @org.jetbrains.annotations.NotNull androidx.constraintlayout.compose.C3677n0 r8, @org.jetbrains.annotations.NotNull androidx.constraintlayout.compose.C3671k0 r9, @org.jetbrains.annotations.NotNull p593s2.C67052a r10) throws androidx.constraintlayout.core.parser.CLParsingException {
        /*
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "margins"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "helper"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            if (r7 != 0) goto L16
            u2.g r7 = r8.m223240k()
            goto L1a
        L16:
            u2.h r7 = r8.m223247s()
        L1a:
            r0 = 1
            s2.c r1 = r10.m210227v(r0)
            boolean r2 = r1 instanceof p593s2.C67052a
            if (r2 == 0) goto Lf5
            s2.a r1 = (p593s2.C67052a) r1
            int r2 = r1.size()
            if (r2 >= r0) goto L2d
            goto Lf5
        L2d:
            int r2 = r1.size()
            r3 = 0
            kotlin.ranges.IntRange r2 = kotlin.ranges.C41123b.m123966D(r3, r2)
            java.util.Iterator r2 = r2.iterator()
        L3a:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L53
            r4 = r2
            kotlin.collections.IntIterator r4 = (kotlin.collections.IntIterator) r4
            int r4 = r4.nextInt()
            java.lang.String r4 = r1.m210220H(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r7.m223229q0(r4)
            goto L3a
        L53:
            int r1 = r10.size()
            r2 = 2
            if (r1 <= r2) goto Lf5
            s2.c r10 = r10.m210227v(r2)
            boolean r1 = r10 instanceof p593s2.C67057f
            if (r1 != 0) goto L64
            goto Lf5
        L64:
            s2.f r10 = (p593s2.C67057f) r10
            java.util.ArrayList r1 = r10.m210225N()
            if (r1 != 0) goto L6e
            goto Lf5
        L6e:
            int r2 = r1.size()
            kotlin.ranges.IntRange r2 = kotlin.ranges.C41123b.m123966D(r3, r2)
            java.util.Iterator r2 = r2.iterator()
        L7a:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto Lf5
            r4 = r2
            kotlin.collections.IntIterator r4 = (kotlin.collections.IntIterator) r4
            int r4 = r4.nextInt()
            java.lang.Object r4 = r1.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = "style"
            boolean r5 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r5)
            if (r5 == 0) goto Le2
            s2.c r4 = r10.m210228w(r4)
            boolean r5 = r4 instanceof p593s2.C67052a
            if (r5 == 0) goto Lb7
            r5 = r4
            s2.a r5 = (p593s2.C67052a) r5
            int r6 = r5.size()
            if (r6 <= r0) goto Lb7
            java.lang.String r4 = r5.m210220H(r3)
            java.lang.String r6 = "styleObject.getString(0)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r6)
            float r5 = r5.m210214B(r0)
            r7.m234848s0(r5)
            goto Lc0
        Lb7:
            java.lang.String r4 = r4.m210230b()
            java.lang.String r5 = "styleObject.content()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
        Lc0:
            java.lang.String r5 = "packed"
            boolean r5 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r5)
            if (r5 == 0) goto Lce
            t2.e$b r4 = p608t2.C71366e.b.PACKED
            r7.m234849t0(r4)
            goto L7a
        Lce:
            java.lang.String r5 = "spread_inside"
            boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r5)
            if (r4 == 0) goto Ldc
            t2.e$b r4 = p608t2.C71366e.b.SPREAD_INSIDE
            r7.m234849t0(r4)
            goto L7a
        Ldc:
            t2.e$b r4 = p608t2.C71366e.b.SPREAD
            r7.m234849t0(r4)
            goto L7a
        Le2:
            if (r7 == 0) goto Led
            java.lang.String r5 = "constraintName"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            m15758e(r8, r9, r10, r7, r4)
            goto L7a
        Led:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r8 = "null cannot be cast to non-null type androidx.constraintlayout.core.state.ConstraintReference"
            r7.<init>(r8)
            throw r7
        Lf5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.compose.C3682q.m15756c(int, androidx.constraintlayout.compose.n0, androidx.constraintlayout.compose.k0, s2.a):void");
    }

    /* renamed from: d */
    public static final Integer m15757d(String str) {
        if (!StringsKt.m130308X0(str, '#', false, 2, null)) {
            return null;
        }
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
        if (strSubstring.length() == 6) {
            strSubstring = Intrinsics.m123821p("FF", strSubstring);
        }
        return Integer.valueOf((int) Long.parseLong(strSubstring, 16));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: e */
    public static final void m15758e(C3677n0 c3677n0, C3671k0 c3671k0, C67057f c67057f, C71362a c71362a, String str) throws CLParsingException {
        float fMo15737d;
        float fMo15737d2;
        C67052a c67052aM210213A = c67057f.m210213A(str);
        if (c67052aM210213A == null || c67052aM210213A.size() <= 1) {
            String strM210223L = c67057f.m210223L(str);
            if (strM210223L != null) {
                C71362a c71362aM223233c = strM210223L.equals(LocalState.JSON_PROPERTY_PARENT) ? c3677n0.m223233c(C71366e.f285957f) : c3677n0.m223233c(strM210223L);
                switch (str.hashCode()) {
                    case -1720785339:
                        if (str.equals("baseline")) {
                            Object key = c71362a.getKey();
                            Intrinsics.checkNotNullExpressionValue(key, "reference.key");
                            c3677n0.m15739v(key);
                            Object key2 = c71362aM223233c.getKey();
                            Intrinsics.checkNotNullExpressionValue(key2, "targetReference.key");
                            c3677n0.m15739v(key2);
                            c71362a.m223186j(c71362aM223233c);
                            break;
                        }
                        break;
                    case -1383228885:
                        if (str.equals("bottom")) {
                            c71362a.m223194n(c71362aM223233c);
                            break;
                        }
                        break;
                    case 100571:
                        if (str.equals("end")) {
                            c71362a.m223206w(c71362aM223233c);
                            break;
                        }
                        break;
                    case 115029:
                        if (str.equals("top")) {
                            c71362a.m223187j0(c71362aM223233c);
                            break;
                        }
                        break;
                    case 109757538:
                        if (str.equals("start")) {
                            c71362a.m223181g0(c71362aM223233c);
                            break;
                        }
                        break;
                }
            }
            return;
        }
        String strM210220H = c67052aM210213A.m210220H(0);
        String strM210222K = c67052aM210213A.m210222K(1);
        if (c67052aM210213A.size() > 2) {
            C67054c c67054cM210218F = c67052aM210213A.m210218F(2);
            Intrinsics.m123812g(c67054cM210218F);
            fMo15737d = c3677n0.mo15737d(C42759h.m134760k(C42759h.m134762p(c3671k0.m15697a(c67054cM210218F))));
        } else {
            fMo15737d = 0.0f;
        }
        if (c67052aM210213A.size() > 3) {
            C67054c c67054cM210218F2 = c67052aM210213A.m210218F(3);
            Intrinsics.m123812g(c67054cM210218F2);
            fMo15737d2 = c3677n0.mo15737d(C42759h.m134760k(C42759h.m134762p(c3671k0.m15697a(c67054cM210218F2))));
        } else {
            fMo15737d2 = 0.0f;
        }
        C71362a c71362aM223233c2 = strM210220H.equals(LocalState.JSON_PROPERTY_PARENT) ? c3677n0.m223233c(C71366e.f285957f) : c3677n0.m223233c(strM210220H);
        switch (str.hashCode()) {
            case -1720785339:
                if (str.equals("baseline") && strM210222K != null) {
                    int iHashCode = strM210222K.hashCode();
                    if (iHashCode == -1720785339) {
                        if (strM210222K.equals("baseline")) {
                            Object key3 = c71362a.getKey();
                            Intrinsics.checkNotNullExpressionValue(key3, "reference.key");
                            c3677n0.m15739v(key3);
                            Object key4 = c71362aM223233c2.getKey();
                            Intrinsics.checkNotNullExpressionValue(key4, "targetReference.key");
                            c3677n0.m15739v(key4);
                            c71362a.m223186j(c71362aM223233c2);
                            break;
                        }
                    } else if (iHashCode == -1383228885) {
                        if (strM210222K.equals("bottom")) {
                            Object key5 = c71362a.getKey();
                            Intrinsics.checkNotNullExpressionValue(key5, "reference.key");
                            c3677n0.m15739v(key5);
                            Object key6 = c71362aM223233c2.getKey();
                            Intrinsics.checkNotNullExpressionValue(key6, "targetReference.key");
                            c3677n0.m15739v(key6);
                            c71362a.m223188k(c71362aM223233c2);
                            break;
                        }
                    } else if (iHashCode == 115029 && strM210222K.equals("top")) {
                        Object key7 = c71362a.getKey();
                        Intrinsics.checkNotNullExpressionValue(key7, "reference.key");
                        c3677n0.m15739v(key7);
                        Object key8 = c71362aM223233c2.getKey();
                        Intrinsics.checkNotNullExpressionValue(key8, "targetReference.key");
                        c3677n0.m15739v(key8);
                        c71362a.m223190l(c71362aM223233c2);
                        break;
                    }
                }
                break;
            case -1498085729:
                if (str.equals(ImageElement.JSON_PROPERTY_CIRCULAR)) {
                    C67054c c67054cM210227v = c67052aM210213A.m210227v(1);
                    Intrinsics.checkNotNullExpressionValue(c67054cM210227v, "constraint.get(1)");
                    c71362a.m223198p(c71362aM223233c2, c3671k0.m15697a(c67054cM210227v), 0.0f);
                    break;
                }
                break;
            case -1383228885:
                if (str.equals("bottom")) {
                    if (!Intrinsics.m123810e(strM210222K, "top")) {
                        if (Intrinsics.m123810e(strM210222K, "bottom")) {
                            c71362a.m223194n(c71362aM223233c2);
                            break;
                        }
                    } else {
                        c71362a.m223196o(c71362aM223233c2);
                        break;
                    }
                }
                break;
            case 100571:
                if (str.equals("end")) {
                    if (!Intrinsics.m123810e(strM210222K, "start")) {
                        if (Intrinsics.m123810e(strM210222K, "end")) {
                            c71362a.m223206w(c71362aM223233c2);
                            break;
                        }
                    } else {
                        c71362a.m223207x(c71362aM223233c2);
                        break;
                    }
                }
                break;
            case 115029:
                if (str.equals("top")) {
                    if (!Intrinsics.m123810e(strM210222K, "top")) {
                        if (Intrinsics.m123810e(strM210222K, "bottom")) {
                            c71362a.m223185i0(c71362aM223233c2);
                            break;
                        }
                    } else {
                        c71362a.m223187j0(c71362aM223233c2);
                        break;
                    }
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    if (!Intrinsics.m123810e(strM210222K, "left")) {
                        if (Intrinsics.m123810e(strM210222K, "right")) {
                            c71362a.m223148G(c71362aM223233c2);
                            break;
                        }
                    } else {
                        c71362a.m223147F(c71362aM223233c2);
                        break;
                    }
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    if (!Intrinsics.m123810e(strM210222K, "left")) {
                        if (Intrinsics.m123810e(strM210222K, "right")) {
                            c71362a.m223157P(c71362aM223233c2);
                            break;
                        }
                    } else {
                        c71362a.m223156O(c71362aM223233c2);
                        break;
                    }
                }
                break;
            case 109757538:
                if (str.equals("start")) {
                    if (!Intrinsics.m123810e(strM210222K, "start")) {
                        if (Intrinsics.m123810e(strM210222K, "end")) {
                            c71362a.m223179f0(c71362aM223233c2);
                            break;
                        }
                    } else {
                        c71362a.m223181g0(c71362aM223233c2);
                        break;
                    }
                }
                break;
        }
        c71362a.mo223150I(Float.valueOf(fMo15737d)).m223151J((int) fMo15737d2);
    }

    /* renamed from: f */
    public static final void m15759f(C67057f c67057f, C71362a c71362a, String str) throws CLParsingException {
        ArrayList<String> arrayListM210225N;
        C67057f c67057fM210217E = c67057f.m210217E(str);
        if (c67057fM210217E == null || (arrayListM210225N = c67057fM210217E.m210225N()) == null) {
            return;
        }
        Iterator<Integer> it = C41123b.m123966D(0, arrayListM210225N.size()).iterator();
        while (it.hasNext()) {
            String str2 = arrayListM210225N.get(((IntIterator) it).nextInt());
            C67054c c67054cM210228w = c67057fM210217E.m210228w(str2);
            if (c67054cM210228w instanceof C67056e) {
                c71362a.m223178f(str2, c67054cM210228w.mo210233k());
            } else if (c67054cM210228w instanceof C67059h) {
                String strM210230b = c67054cM210228w.m210230b();
                Intrinsics.checkNotNullExpressionValue(strM210230b, "value.content()");
                Integer numM15757d = m15757d(strM210230b);
                if (numM15757d != null) {
                    c71362a.m223176e(str2, numM15757d.intValue());
                }
            }
        }
    }

    /* renamed from: g */
    public static final void m15760g(@NotNull String content, @NotNull ArrayList<DesignElement> list) throws CLParsingException {
        C67057f c67057f;
        ArrayList<String> arrayList;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(list, "list");
        C67057f c67057fM210246d = C67058g.m210246d(content);
        ArrayList<String> arrayListM210225N = c67057fM210246d.m210225N();
        if (arrayListM210225N == null) {
            return;
        }
        int i14 = 0;
        Iterator<Integer> it = C41123b.m123966D(0, arrayListM210225N.size()).iterator();
        while (it.hasNext()) {
            String str = arrayListM210225N.get(((IntIterator) it).nextInt());
            C67054c c67054cM210228w = c67057fM210246d.m210228w(str);
            if (Intrinsics.m123810e(str, "Design")) {
                if (c67054cM210228w == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.core.parser.CLObject");
                }
                C67057f c67057f2 = (C67057f) c67054cM210228w;
                ArrayList<String> arrayListM210225N2 = c67057f2.m210225N();
                if (arrayListM210225N2 == null) {
                    return;
                }
                Iterator<Integer> it4 = C41123b.m123966D(i14, arrayListM210225N2.size()).iterator();
                while (it4.hasNext()) {
                    String elementName = arrayListM210225N2.get(((IntIterator) it4).nextInt());
                    C67054c c67054cM210228w2 = c67057f2.m210228w(elementName);
                    if (c67054cM210228w2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.core.parser.CLObject");
                    }
                    C67057f c67057f3 = (C67057f) c67054cM210228w2;
                    System.out.printf("element found <" + ((Object) elementName) + '>', new Object[i14]);
                    String strM210223L = c67057f3.m210223L("type");
                    if (strM210223L != null) {
                        HashMap map = new HashMap();
                        int size = c67057f3.size() - 1;
                        if (size >= 0) {
                            int i15 = i14;
                            while (true) {
                                int i16 = i15 + 1;
                                C67054c c67054cM210227v = c67057f3.m210227v(i15);
                                if (c67054cM210227v == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.core.parser.CLKey");
                                }
                                C67055d c67055d = (C67055d) c67054cM210227v;
                                String paramName = c67055d.m210230b();
                                C67054c c67054cM210242Q = c67055d.m210242Q();
                                c67057f = c67057fM210246d;
                                String strM210230b = c67054cM210242Q == null ? null : c67054cM210242Q.m210230b();
                                arrayList = arrayListM210225N;
                                if (strM210230b != null) {
                                    Intrinsics.checkNotNullExpressionValue(paramName, "paramName");
                                    map.put(paramName, strM210230b);
                                }
                                if (i15 == size) {
                                    break;
                                }
                                i15 = i16;
                                arrayListM210225N = arrayList;
                                c67057fM210246d = c67057f;
                            }
                        } else {
                            c67057f = c67057fM210246d;
                            arrayList = arrayListM210225N;
                        }
                        Intrinsics.checkNotNullExpressionValue(elementName, "elementName");
                        list.add(new DesignElement(elementName, strM210223L, map));
                    } else {
                        c67057f = c67057fM210246d;
                        arrayList = arrayListM210225N;
                    }
                    arrayListM210225N = arrayList;
                    c67057fM210246d = c67057f;
                    i14 = 0;
                }
            }
            arrayListM210225N = arrayListM210225N;
            c67057fM210246d = c67057fM210246d;
            i14 = 0;
        }
    }

    /* renamed from: h */
    public static final C71363b m15761h(C67057f c67057f, String str, C3677n0 c3677n0) throws CLParsingException {
        C67054c c67054cM210228w = c67057f.m210228w(str);
        C71363b c71363bM223210a = C71363b.m223210a(0);
        Intrinsics.checkNotNullExpressionValue(c71363bM223210a, "Fixed(0)");
        if (c67054cM210228w instanceof C67059h) {
            String strM210230b = c67054cM210228w.m210230b();
            Intrinsics.checkNotNullExpressionValue(strM210230b, "dimensionElement.content()");
            return m15762i(strM210230b);
        }
        if (c67054cM210228w instanceof C67056e) {
            C71363b c71363bM223210a2 = C71363b.m223210a(c3677n0.mo15737d(C42759h.m134760k(C42759h.m134762p(c67057f.m210215C(str)))));
            Intrinsics.checkNotNullExpressionValue(c71363bM223210a2, "Fixed(\n            state.convertDimension(\n                Dp(\n                    element.getFloat(constraintName)\n                )\n            )\n        )");
            return c71363bM223210a2;
        }
        if (c67054cM210228w instanceof C67057f) {
            C67057f c67057f2 = (C67057f) c67054cM210228w;
            String strM210223L = c67057f2.m210223L("value");
            if (strM210223L != null) {
                c71363bM223210a = m15762i(strM210223L);
            }
            C67054c c67054cM210219G = c67057f2.m210219G("min");
            if (c67054cM210219G != null) {
                if (c67054cM210219G instanceof C67056e) {
                    c71363bM223210a.m223223n(c3677n0.mo15737d(C42759h.m134760k(C42759h.m134762p(c67054cM210219G.mo210233k()))));
                } else if (c67054cM210219G instanceof C67059h) {
                    c71363bM223210a.m223224o(C71363b.f285940j);
                }
            }
            C67054c c67054cM210219G2 = c67057f2.m210219G("max");
            if (c67054cM210219G2 != null) {
                if (c67054cM210219G2 instanceof C67056e) {
                    c71363bM223210a.m223221l(c3677n0.mo15737d(C42759h.m134760k(C42759h.m134762p(c67054cM210219G2.mo210233k()))));
                    return c71363bM223210a;
                }
                if (c67054cM210219G2 instanceof C67059h) {
                    c71363bM223210a.m223222m(C71363b.f285940j);
                }
            }
        }
        return c71363bM223210a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* renamed from: i */
    public static final C71363b m15762i(String str) {
        C71363b c71363bM223210a = C71363b.m223210a(0);
        Intrinsics.checkNotNullExpressionValue(c71363bM223210a, "Fixed(0)");
        switch (str.hashCode()) {
            case -1460244870:
                if (str.equals("preferWrap")) {
                    C71363b c71363bM223215f = C71363b.m223215f(C71363b.f285940j);
                    Intrinsics.checkNotNullExpressionValue(c71363bM223215f, "Suggested(WRAP_DIMENSION)");
                    return c71363bM223215f;
                }
                break;
            case -995424086:
                if (str.equals(LocalState.JSON_PROPERTY_PARENT)) {
                    C71363b c71363bM223212c = C71363b.m223212c();
                    Intrinsics.checkNotNullExpressionValue(c71363bM223212c, "Parent()");
                    return c71363bM223212c;
                }
                break;
            case -895684237:
                if (str.equals("spread")) {
                    C71363b c71363bM223215f2 = C71363b.m223215f(C71363b.f285941k);
                    Intrinsics.checkNotNullExpressionValue(c71363bM223215f2, "Suggested(SPREAD_DIMENSION)");
                    return c71363bM223215f2;
                }
                break;
            case 3657802:
                if (str.equals(LayoutFlexElement.JSON_PROPERTY_WRAP)) {
                    C71363b c71363bM223216g = C71363b.m223216g();
                    Intrinsics.checkNotNullExpressionValue(c71363bM223216g, "Wrap()");
                    return c71363bM223216g;
                }
                break;
        }
        if (StringsKt.m130311Z(str, '%', false, 2, null)) {
            C71363b c71363bM223227r = C71363b.m223213d(0, Float.parseFloat(StringsKt.m130336l1(str, '%', null, 2, null)) / 100.0f).m223227r(0);
            Intrinsics.checkNotNullExpressionValue(c71363bM223227r, "Percent(0, percentValue).suggested(0)");
            return c71363bM223227r;
        }
        if (!StringsKt.m130299T(str, ':', false, 2, null)) {
            return c71363bM223210a;
        }
        C71363b c71363bM223228s = C71363b.m223214e(str).m223228s(C71363b.f285941k);
        Intrinsics.checkNotNullExpressionValue(c71363bM223228s, "Ratio(dimensionString).suggested(SPREAD_DIMENSION)");
        return c71363bM223228s;
    }

    /* renamed from: j */
    public static final void m15763j(@NotNull C3677n0 state, @NotNull C3671k0 layoutVariables, @NotNull Object json) throws CLParsingException {
        C67057f c67057f;
        ArrayList<String> arrayListM210225N;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(layoutVariables, "layoutVariables");
        Intrinsics.checkNotNullParameter(json, "json");
        if ((json instanceof C67057f) && (arrayListM210225N = (c67057f = (C67057f) json).m210225N()) != null) {
            Iterator<Integer> it = C41123b.m123966D(0, arrayListM210225N.size()).iterator();
            while (it.hasNext()) {
                String elementName = arrayListM210225N.get(((IntIterator) it).nextInt());
                C67054c c67054cM210228w = c67057f.m210228w(elementName);
                Intrinsics.checkNotNullExpressionValue(elementName, "elementName");
                ArrayList<String> arrayListM15698b = layoutVariables.m15698b(elementName);
                if (arrayListM15698b != null && (c67054cM210228w instanceof C67057f)) {
                    Iterator<String> it4 = arrayListM15698b.iterator();
                    while (it4.hasNext()) {
                        String id4 = it4.next();
                        Intrinsics.checkNotNullExpressionValue(id4, "id");
                        m15769p(state, layoutVariables, id4, (C67057f) c67054cM210228w);
                    }
                }
            }
        }
    }

    /* renamed from: k */
    public static final void m15764k(int i14, @NotNull C3677n0 state, @NotNull C67052a helper) throws CLParsingException {
        C67057f c67057f;
        String strM210223L;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(helper, "helper");
        C67054c c67054cM210227v = helper.m210227v(1);
        if ((c67054cM210227v instanceof C67057f) && (strM210223L = (c67057f = (C67057f) c67054cM210227v).m210223L("id")) != null) {
            m15765l(i14, state, strM210223L, c67057f);
        }
    }

    /* renamed from: l */
    public static final void m15765l(int i14, C3677n0 c3677n0, String str, C67057f c67057f) {
        ArrayList<String> arrayListM210225N = c67057f.m210225N();
        if (arrayListM210225N == null) {
            return;
        }
        C71362a c71362aM223233c = c3677n0.m223233c(str);
        if (i14 == 0) {
            c3677n0.m223241l(str);
        } else {
            c3677n0.m223248t(str);
        }
        InterfaceC74668e interfaceC74668eMo223174d = c71362aM223233c.mo223174d();
        if (interfaceC74668eMo223174d == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.core.state.helpers.GuidelineReference");
        }
        C74669f c74669f = (C74669f) interfaceC74668eMo223174d;
        Iterator<Integer> it = C41123b.m123966D(0, arrayListM210225N.size()).iterator();
        while (it.hasNext()) {
            String str2 = arrayListM210225N.get(((IntIterator) it).nextInt());
            if (str2 != null) {
                int iHashCode = str2.hashCode();
                if (iHashCode != -678927291) {
                    if (iHashCode != 100571) {
                        if (iHashCode == 109757538 && str2.equals("start")) {
                            c74669f.m234853h(Integer.valueOf(c3677n0.mo15737d(C42759h.m134760k(C42759h.m134762p(c67057f.m210215C(str2))))));
                        }
                    } else if (str2.equals("end")) {
                        c74669f.m234850e(Integer.valueOf(c3677n0.mo15737d(C42759h.m134760k(C42759h.m134762p(c67057f.m210215C(str2))))));
                    }
                } else if (str2.equals("percent")) {
                    c74669f.m234851f(c67057f.m210215C(str2));
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: m */
    public static final void m15766m(@NotNull C3677n0 state, @NotNull C3671k0 layoutVariables, @NotNull Object element) throws CLParsingException {
        String strM210220H;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(layoutVariables, "layoutVariables");
        Intrinsics.checkNotNullParameter(element, "element");
        if (element instanceof C67052a) {
            C67052a c67052a = (C67052a) element;
            Iterator<Integer> it = C41123b.m123966D(0, c67052a.size()).iterator();
            while (it.hasNext()) {
                C67054c c67054cM210227v = c67052a.m210227v(((IntIterator) it).nextInt());
                if (c67054cM210227v instanceof C67052a) {
                    C67052a c67052a2 = (C67052a) c67054cM210227v;
                    if (c67052a2.size() > 1 && (strM210220H = c67052a2.m210220H(0)) != null) {
                        switch (strM210220H.hashCode()) {
                            case -1785507558:
                                if (!strM210220H.equals("vGuideline")) {
                                    break;
                                } else {
                                    m15764k(1, state, c67052a2);
                                    break;
                                }
                            case -1252464839:
                                if (!strM210220H.equals("hChain")) {
                                    break;
                                } else {
                                    m15756c(0, state, layoutVariables, c67052a2);
                                    break;
                                }
                            case -851656725:
                                if (!strM210220H.equals("vChain")) {
                                    break;
                                } else {
                                    m15756c(1, state, layoutVariables, c67052a2);
                                    break;
                                }
                            case 965681512:
                                if (!strM210220H.equals("hGuideline")) {
                                    break;
                                } else {
                                    m15764k(0, state, c67052a2);
                                    break;
                                }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: n */
    public static final void m15767n(@NotNull String content, @NotNull C3677n0 state, @NotNull C3671k0 layoutVariables) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(layoutVariables, "layoutVariables");
        try {
            C67057f c67057fM210246d = C67058g.m210246d(content);
            ArrayList<String> arrayListM210225N = c67057fM210246d.m210225N();
            if (arrayListM210225N == null) {
                return;
            }
            Iterator<Integer> it = C41123b.m123966D(0, arrayListM210225N.size()).iterator();
            while (it.hasNext()) {
                String elementName = arrayListM210225N.get(((IntIterator) it).nextInt());
                C67054c element = c67057fM210246d.m210228w(elementName);
                if (elementName != null) {
                    int iHashCode = elementName.hashCode();
                    if (iHashCode != -1824489883) {
                        if (iHashCode != 1875016085) {
                            if (iHashCode == 1921490263 && elementName.equals("Variables")) {
                                Intrinsics.checkNotNullExpressionValue(element, "element");
                                m15768o(state, layoutVariables, element);
                            }
                        } else if (elementName.equals("Generate")) {
                            Intrinsics.checkNotNullExpressionValue(element, "element");
                            m15763j(state, layoutVariables, element);
                        }
                    } else if (elementName.equals("Helpers")) {
                        Intrinsics.checkNotNullExpressionValue(element, "element");
                        m15766m(state, layoutVariables, element);
                    }
                }
                if (element instanceof C67057f) {
                    String strM15754a = m15754a((C67057f) element);
                    if (strM15754a != null) {
                        int iHashCode2 = strM15754a.hashCode();
                        if (iHashCode2 != -1785507558) {
                            if (iHashCode2 != -333143113) {
                                if (iHashCode2 == 965681512 && strM15754a.equals("hGuideline")) {
                                    Intrinsics.checkNotNullExpressionValue(elementName, "elementName");
                                    m15765l(0, state, elementName, (C67057f) element);
                                }
                            } else if (strM15754a.equals("barrier")) {
                                Intrinsics.checkNotNullExpressionValue(elementName, "elementName");
                                m15755b(state, elementName, (C67057f) element);
                            }
                        } else if (strM15754a.equals("vGuideline")) {
                            Intrinsics.checkNotNullExpressionValue(elementName, "elementName");
                            m15765l(1, state, elementName, (C67057f) element);
                        }
                    } else {
                        Intrinsics.checkNotNullExpressionValue(elementName, "elementName");
                        m15769p(state, layoutVariables, elementName, (C67057f) element);
                    }
                } else if (element instanceof C67056e) {
                    Intrinsics.checkNotNullExpressionValue(elementName, "elementName");
                    layoutVariables.m15701e(elementName, ((C67056e) element).m210244v());
                }
            }
        } catch (CLParsingException e14) {
            System.err.println(Intrinsics.m123821p("Error parsing JSON ", e14));
        }
    }

    /* renamed from: o */
    public static final void m15768o(@NotNull C3677n0 state, @NotNull C3671k0 layoutVariables, @NotNull Object json) throws CLParsingException {
        C67057f c67057f;
        ArrayList<String> arrayListM210225N;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(layoutVariables, "layoutVariables");
        Intrinsics.checkNotNullParameter(json, "json");
        if ((json instanceof C67057f) && (arrayListM210225N = (c67057f = (C67057f) json).m210225N()) != null) {
            Iterator<Integer> it = C41123b.m123966D(0, arrayListM210225N.size()).iterator();
            while (it.hasNext()) {
                String elementName = arrayListM210225N.get(((IntIterator) it).nextInt());
                C67054c c67054cM210228w = c67057f.m210228w(elementName);
                if (c67054cM210228w instanceof C67056e) {
                    Intrinsics.checkNotNullExpressionValue(elementName, "elementName");
                    layoutVariables.m15701e(elementName, ((C67056e) c67054cM210228w).m210244v());
                } else if (c67054cM210228w instanceof C67057f) {
                    C67057f c67057f2 = (C67057f) c67054cM210228w;
                    if (c67057f2.m210224M(UrlParamsAndKeys.originKey) && c67057f2.m210224M(UrlParamsAndKeys.destinationKey)) {
                        C67054c c67054cM210228w2 = c67057f2.m210228w(UrlParamsAndKeys.originKey);
                        Intrinsics.checkNotNullExpressionValue(c67054cM210228w2, "element[\"from\"]");
                        float fM15697a = layoutVariables.m15697a(c67054cM210228w2);
                        C67054c c67054cM210228w3 = c67057f2.m210228w(UrlParamsAndKeys.destinationKey);
                        Intrinsics.checkNotNullExpressionValue(c67054cM210228w3, "element[\"to\"]");
                        float fM15697a2 = layoutVariables.m15697a(c67054cM210228w3);
                        String strM210223L = c67057f2.m210223L("prefix");
                        if (strM210223L == null) {
                            strM210223L = "";
                        }
                        String strM210223L2 = c67057f2.m210223L("postfix");
                        String str = strM210223L2 == null ? "" : strM210223L2;
                        Intrinsics.checkNotNullExpressionValue(elementName, "elementName");
                        layoutVariables.m15700d(elementName, fM15697a, fM15697a2, 1.0f, strM210223L, str);
                    } else if (c67057f2.m210224M(UrlParamsAndKeys.originKey) && c67057f2.m210224M("step")) {
                        C67054c c67054cM210228w4 = c67057f2.m210228w(UrlParamsAndKeys.originKey);
                        Intrinsics.checkNotNullExpressionValue(c67054cM210228w4, "element[\"from\"]");
                        float fM15697a3 = layoutVariables.m15697a(c67054cM210228w4);
                        C67054c c67054cM210228w5 = c67057f2.m210228w("step");
                        Intrinsics.checkNotNullExpressionValue(c67054cM210228w5, "element[\"step\"]");
                        float fM15697a4 = layoutVariables.m15697a(c67054cM210228w5);
                        Intrinsics.checkNotNullExpressionValue(elementName, "elementName");
                        layoutVariables.m15699c(elementName, fM15697a3, fM15697a4);
                    } else if (c67057f2.m210224M("ids")) {
                        C67052a c67052aM210229y = c67057f2.m210229y("ids");
                        ArrayList<String> arrayList = new ArrayList<>();
                        int size = c67052aM210229y.size();
                        if (size > 0) {
                            int i14 = 0;
                            while (true) {
                                int i15 = i14 + 1;
                                arrayList.add(c67052aM210229y.m210220H(i14));
                                if (i15 >= size) {
                                    break;
                                } else {
                                    i14 = i15;
                                }
                            }
                        }
                        Intrinsics.checkNotNullExpressionValue(elementName, "elementName");
                        layoutVariables.m15702f(elementName, arrayList);
                    } else if (c67057f2.m210224M("tag")) {
                        ArrayList<String> arrayIds = state.m223236g(c67057f2.m210221J("tag"));
                        Intrinsics.checkNotNullExpressionValue(elementName, "elementName");
                        Intrinsics.checkNotNullExpressionValue(arrayIds, "arrayIds");
                        layoutVariables.m15702f(elementName, arrayIds);
                    }
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: p */
    public static final void m15769p(@NotNull C3677n0 state, @NotNull C3671k0 layoutVariables, @NotNull String elementName, @NotNull C67057f element) throws CLParsingException {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(layoutVariables, "layoutVariables");
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        Intrinsics.checkNotNullParameter(element, "element");
        C71362a reference = state.m223233c(elementName);
        if (reference.m223143B() == null) {
            reference.m223175d0(C71363b.m223216g());
        }
        if (reference.m223209z() == null) {
            reference.m223164W(C71363b.m223216g());
        }
        ArrayList<String> arrayListM210225N = element.m210225N();
        if (arrayListM210225N == null) {
            return;
        }
        Iterator<Integer> it = C41123b.m123966D(0, arrayListM210225N.size()).iterator();
        while (it.hasNext()) {
            String constraintName = arrayListM210225N.get(((IntIterator) it).nextInt());
            if (constraintName != null) {
                switch (constraintName.hashCode()) {
                    case -1448775240:
                        if (!constraintName.equals("centerVertically")) {
                            break;
                        } else {
                            String strM210221J = element.m210221J(constraintName);
                            C71362a c71362aM223233c = strM210221J.equals(LocalState.JSON_PROPERTY_PARENT) ? state.m223233c(C71366e.f285957f) : state.m223233c(strM210221J);
                            reference.m223187j0(c71362aM223233c);
                            reference.m223194n(c71362aM223233c);
                            break;
                        }
                    case -1364013995:
                        if (!constraintName.equals("center")) {
                            break;
                        } else {
                            String strM210221J2 = element.m210221J(constraintName);
                            C71362a c71362aM223233c2 = strM210221J2.equals(LocalState.JSON_PROPERTY_PARENT) ? state.m223233c(C71366e.f285957f) : state.m223233c(strM210221J2);
                            reference.m223181g0(c71362aM223233c2);
                            reference.m223206w(c71362aM223233c2);
                            reference.m223187j0(c71362aM223233c2);
                            reference.m223194n(c71362aM223233c2);
                            break;
                        }
                    case -1349088399:
                        if (!constraintName.equals(C20312i.a.f69510m)) {
                            break;
                        } else {
                            Intrinsics.checkNotNullExpressionValue(reference, "reference");
                            m15759f(element, reference, constraintName);
                            break;
                        }
                    case -1249320806:
                        if (!constraintName.equals("rotationX")) {
                            break;
                        } else {
                            C67054c c67054cM210228w = element.m210228w(constraintName);
                            Intrinsics.checkNotNullExpressionValue(c67054cM210228w, "element[constraintName]");
                            reference.m223158Q(layoutVariables.m15697a(c67054cM210228w));
                            break;
                        }
                    case -1249320805:
                        if (!constraintName.equals("rotationY")) {
                            break;
                        } else {
                            C67054c c67054cM210228w2 = element.m210228w(constraintName);
                            Intrinsics.checkNotNullExpressionValue(c67054cM210228w2, "element[constraintName]");
                            reference.m223159R(layoutVariables.m15697a(c67054cM210228w2));
                            break;
                        }
                    case -1249320804:
                        if (!constraintName.equals("rotationZ")) {
                            break;
                        } else {
                            C67054c c67054cM210228w3 = element.m210228w(constraintName);
                            Intrinsics.checkNotNullExpressionValue(c67054cM210228w3, "element[constraintName]");
                            reference.m223160S(layoutVariables.m15697a(c67054cM210228w3));
                            break;
                        }
                    case -1225497657:
                        if (!constraintName.equals("translationX")) {
                            break;
                        } else {
                            C67054c c67054cM210228w4 = element.m210228w(constraintName);
                            Intrinsics.checkNotNullExpressionValue(c67054cM210228w4, "element[constraintName]");
                            reference.m223189k0(layoutVariables.m15697a(c67054cM210228w4));
                            break;
                        }
                    case -1225497656:
                        if (!constraintName.equals("translationY")) {
                            break;
                        } else {
                            C67054c c67054cM210228w5 = element.m210228w(constraintName);
                            Intrinsics.checkNotNullExpressionValue(c67054cM210228w5, "element[constraintName]");
                            reference.m223191l0(layoutVariables.m15697a(c67054cM210228w5));
                            break;
                        }
                    case -1225497655:
                        if (!constraintName.equals("translationZ")) {
                            break;
                        } else {
                            C67054c c67054cM210228w6 = element.m210228w(constraintName);
                            Intrinsics.checkNotNullExpressionValue(c67054cM210228w6, "element[constraintName]");
                            reference.m223193m0(layoutVariables.m15697a(c67054cM210228w6));
                            break;
                        }
                    case -1221029593:
                        if (!constraintName.equals(OTUXParamsKeys.OT_UX_HEIGHT)) {
                            break;
                        } else {
                            reference.m223164W(m15761h(element, constraintName, state));
                            break;
                        }
                    case -987906986:
                        if (!constraintName.equals("pivotX")) {
                            break;
                        } else {
                            C67054c c67054cM210228w7 = element.m210228w(constraintName);
                            Intrinsics.checkNotNullExpressionValue(c67054cM210228w7, "element[constraintName]");
                            reference.m223153L(layoutVariables.m15697a(c67054cM210228w7));
                            break;
                        }
                    case -987906985:
                        if (!constraintName.equals("pivotY")) {
                            break;
                        } else {
                            C67054c c67054cM210228w8 = element.m210228w(constraintName);
                            Intrinsics.checkNotNullExpressionValue(c67054cM210228w8, "element[constraintName]");
                            reference.m223154M(layoutVariables.m15697a(c67054cM210228w8));
                            break;
                        }
                    case -908189618:
                        if (!constraintName.equals("scaleX")) {
                            break;
                        } else {
                            C67054c c67054cM210228w9 = element.m210228w(constraintName);
                            Intrinsics.checkNotNullExpressionValue(c67054cM210228w9, "element[constraintName]");
                            reference.m223161T(layoutVariables.m15697a(c67054cM210228w9));
                            break;
                        }
                    case -908189617:
                        if (!constraintName.equals("scaleY")) {
                            break;
                        } else {
                            C67054c c67054cM210228w10 = element.m210228w(constraintName);
                            Intrinsics.checkNotNullExpressionValue(c67054cM210228w10, "element[constraintName]");
                            reference.m223162U(layoutVariables.m15697a(c67054cM210228w10));
                            break;
                        }
                    case -61505906:
                        if (!constraintName.equals("vWeight")) {
                            break;
                        } else {
                            C67054c c67054cM210228w11 = element.m210228w(constraintName);
                            Intrinsics.checkNotNullExpressionValue(c67054cM210228w11, "element[constraintName]");
                            reference.m223171b0(layoutVariables.m15697a(c67054cM210228w11));
                            break;
                        }
                    case 92909918:
                        if (!constraintName.equals("alpha")) {
                            break;
                        } else {
                            C67054c c67054cM210228w12 = element.m210228w(constraintName);
                            Intrinsics.checkNotNullExpressionValue(c67054cM210228w12, "element[constraintName]");
                            reference.m223180g(layoutVariables.m15697a(c67054cM210228w12));
                            break;
                        }
                    case 98116417:
                        if (!constraintName.equals("hBias")) {
                            break;
                        } else {
                            C67054c c67054cM210228w13 = element.m210228w(constraintName);
                            Intrinsics.checkNotNullExpressionValue(c67054cM210228w13, "element[constraintName]");
                            reference.m223145D(layoutVariables.m15697a(c67054cM210228w13));
                            break;
                        }
                    case 111045711:
                        if (!constraintName.equals("vBias")) {
                            break;
                        } else {
                            C67054c c67054cM210228w14 = element.m210228w(constraintName);
                            Intrinsics.checkNotNullExpressionValue(c67054cM210228w14, "element[constraintName]");
                            reference.m223195n0(layoutVariables.m15697a(c67054cM210228w14));
                            break;
                        }
                    case 113126854:
                        if (!constraintName.equals(OTUXParamsKeys.OT_UX_WIDTH)) {
                            break;
                        } else {
                            reference.m223175d0(m15761h(element, constraintName, state));
                            break;
                        }
                    case 398344448:
                        if (!constraintName.equals("hWeight")) {
                            break;
                        } else {
                            C67054c c67054cM210228w15 = element.m210228w(constraintName);
                            Intrinsics.checkNotNullExpressionValue(c67054cM210228w15, "element[constraintName]");
                            reference.m223166Y(layoutVariables.m15697a(c67054cM210228w15));
                            break;
                        }
                    case 1404070310:
                        if (!constraintName.equals("centerHorizontally")) {
                            break;
                        } else {
                            String strM210221J3 = element.m210221J(constraintName);
                            C71362a c71362aM223233c3 = strM210221J3.equals(LocalState.JSON_PROPERTY_PARENT) ? state.m223233c(C71366e.f285957f) : state.m223233c(strM210221J3);
                            reference.m223181g0(c71362aM223233c3);
                            reference.m223206w(c71362aM223233c3);
                            break;
                        }
                    case 1941332754:
                        if (!constraintName.equals("visibility")) {
                            break;
                        } else {
                            String strM210221J4 = element.m210221J(constraintName);
                            if (strM210221J4 != null) {
                                int iHashCode = strM210221J4.hashCode();
                                if (iHashCode == -1901805651) {
                                    if (!strM210221J4.equals("invisible")) {
                                        break;
                                    } else {
                                        reference.m223197o0(4);
                                        break;
                                    }
                                } else if (iHashCode == 3178655) {
                                    if (!strM210221J4.equals("gone")) {
                                        break;
                                    } else {
                                        reference.m223197o0(8);
                                        break;
                                    }
                                } else if (iHashCode != 466743410 || !strM210221J4.equals("visible")) {
                                    break;
                                } else {
                                    reference.m223197o0(0);
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        break;
                }
            }
            Intrinsics.checkNotNullExpressionValue(reference, "reference");
            Intrinsics.checkNotNullExpressionValue(constraintName, "constraintName");
            m15758e(state, layoutVariables, element, reference, constraintName);
        }
    }
}
