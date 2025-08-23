package uh2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72574c;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.AbstractC54951c;
import nd3.AbstractC54976y;
import nd3.EGDSToolBarActionElement;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomToolbarContent.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aW\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a3\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnd3/c;", "iconContent", "Lnd3/y;", "toolbarType", "", "isEnabled", "Landroidx/compose/ui/Modifier;", "modifier", "", "iconContentDescription", "onClickLabel", "Lkotlin/Function0;", "", "onClick", PhoneLaunchActivity.TAG, "(Lnd3/c;Lnd3/y;ZLandroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lnd3/a;", "action", "Lkotlin/Function1;", "onActionItemClick", "h", "(Lnd3/a;Lnd3/y;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uh2.r */
/* loaded from: classes19.dex */
public final class C75656r {
    /* JADX WARN: Removed duplicated region for block: B:102:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0110  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237040f(@org.jetbrains.annotations.NotNull final nd3.AbstractC54951c r18, @org.jetbrains.annotations.NotNull final nd3.AbstractC54976y r19, final boolean r20, androidx.compose.p019ui.Modifier r21, java.lang.String r22, java.lang.String r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uh2.C75656r.m237040f(nd3.c, nd3.y, boolean, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m237041g(AbstractC54951c abstractC54951c, AbstractC54976y abstractC54976y, boolean z14, Modifier modifier, String str, String str2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237040f(abstractC54951c, abstractC54976y, z14, modifier, str, str2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m237042h(@NotNull final EGDSToolBarActionElement action, @NotNull AbstractC54976y abstractC54976y, @NotNull final Function1<? super EGDSToolBarActionElement, Unit> onActionItemClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AbstractC54976y toolbarType = abstractC54976y;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        Intrinsics.checkNotNullParameter(onActionItemClick, "onActionItemClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-303823401);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(action) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(toolbarType) : interfaceC3048aMo12172C.mo12203Q(toolbarType) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onActionItemClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-303823401, i15, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.CustomToolBarActions (CustomToolbarContent.kt:49)");
            }
            int i16 = AbstractC54976y.f217504c;
            AbstractC75663y abstractC75663yM228665d = C72574c.m228665d(toolbarType, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | i16);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "toolbarActionItems");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            if (action.getIconContent() instanceof AbstractC54951c.a) {
                interfaceC3048aMo12172C.mo12271u(654172789);
                AbstractC54951c iconContent = action.getIconContent();
                Intrinsics.m123813h(iconContent, "null cannot be cast to non-null type com.expediagroup.egds.components.core.model.toolbar.EGDSToolBarActionIconContent.Any");
                ((AbstractC54951c.a) iconContent).m171027a().invoke(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                String title = action.getTitle();
                if (title == null || title.length() == 0) {
                    interfaceC3048aMo12172C.mo12271u(654333679);
                    AbstractC54951c iconContent2 = action.getIconContent();
                    if (iconContent2 != null) {
                        boolean enabled = action.getEnabled();
                        String contentDescription = action.getContentDescription();
                        String onClickLabel = action.getOnClickLabel();
                        interfaceC3048aMo12172C.mo12271u(-338306175);
                        boolean z14 = ((i15 & 896) == 256) | ((i15 & 14) == 4);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: uh2.m
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C75656r.m237044j(onActionItemClick, action);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        m237040f(iconContent2, abstractC54976y, enabled, null, contentDescription, onClickLabel, (Function0) objMo12199O, interfaceC3048aMo12172C, (i15 & 112) | AbstractC54951c.f217383a | (i16 << 3), 8);
                        interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    toolbarType = abstractC54976y;
                } else if (action.getIconContent() != null) {
                    interfaceC3048aMo12172C.mo12271u(654867096);
                    boolean enabled2 = action.getEnabled();
                    AbstractC54951c iconContent3 = action.getIconContent();
                    Intrinsics.m123812g(iconContent3);
                    EGDSToolBarActionIconElement eGDSToolBarActionIconElement = new EGDSToolBarActionIconElement(iconContent3, action.getContentDescription(), null, 4, null);
                    String title2 = action.getTitle();
                    interfaceC3048aMo12172C.mo12271u(1129514722);
                    boolean z15 = ((i15 & 896) == 256) | ((i15 & 14) == 4);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: uh2.n
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C75656r.m237045k(onActionItemClick, action);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    toolbarType = abstractC54976y;
                    C75647i.m237012m(abstractC75663yM228665d, enabled2, null, eGDSToolBarActionIconElement, title2, toolbarType, (Function0) objMo12199O2, action.getOnClickLabel(), interfaceC3048aMo12172C, (AbstractC54951c.f217383a << 9) | (i16 << 15) | ((i15 << 12) & 458752), 4);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(655366537);
                    boolean enabled3 = action.getEnabled();
                    String title3 = action.getTitle();
                    interfaceC3048aMo12172C.mo12271u(1129527330);
                    boolean z16 = ((i15 & 896) == 256) | ((i15 & 14) == 4);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: uh2.o
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C75656r.m237046l(onActionItemClick, action);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    toolbarType = abstractC54976y;
                    C75647i.m237012m(abstractC75663yM228665d, enabled3, null, null, title3, toolbarType, (Function0) objMo12199O3, action.getOnClickLabel(), interfaceC3048aMo12172C, (i16 << 15) | ((i15 << 12) & 458752), 12);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uh2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75656r.m237043i(action, toolbarType, onActionItemClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m237043i(EGDSToolBarActionElement eGDSToolBarActionElement, AbstractC54976y abstractC54976y, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m237042h(eGDSToolBarActionElement, abstractC54976y, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m237044j(Function1 function1, EGDSToolBarActionElement eGDSToolBarActionElement) {
        function1.invoke(eGDSToolBarActionElement);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m237045k(Function1 function1, EGDSToolBarActionElement eGDSToolBarActionElement) {
        function1.invoke(eGDSToolBarActionElement);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m237046l(Function1 function1, EGDSToolBarActionElement eGDSToolBarActionElement) {
        function1.invoke(eGDSToolBarActionElement);
        return Unit.f159932a;
    }
}
