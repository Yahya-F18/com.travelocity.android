package vs2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.InterfaceC8626k0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p804z9.C86932a;
import p804z9.C86936e;
import p804z9.C86943l;
import p804z9.C86944m;
import p804z9.C86945n;
import p804z9.C86946o;
import p804z9.InterfaceC86937f;
import p804z9.InterfaceC86940i;
import p804z9.InterfaceC86942k;

/* compiled from: TabItem.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001aI\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aS\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aG\u0010\u001a\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c²\u0006\u000e\u0010\u0015\u001a\u0004\u0018\u00010\u00148\nX\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u00020\u00188\nX\u008a\u0084\u0002"}, m122960d2 = {"", "tabText", "Lh1/c;", "tabIcon", "contentDescription", "", "isSelected", "hasBadge", "Lkotlin/Function0;", "", "onClick", "m", "(Ljava/lang/String;Lh1/c;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", IconElement.JSON_PROPERTY_ICON, TextNodeElement.JSON_PROPERTY_TEXT, "Ln0/d3;", "shouldDiscoverAnimationPlay", "onFinish", PhoneLaunchActivity.TAG, "(ZLh1/c;Ljava/lang/String;Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lcom/airbnb/lottie/h;", "composition", "Lz9/l;", "dynamicProperties", "", "preloaderProgress", "j", "(Lkotlin/jvm/functions/Function0;Lcom/airbnb/lottie/h;Lz9/l;FLjava/lang/String;ZLandroidx/compose/runtime/a;I)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vs2.f */
/* loaded from: classes2.dex */
public final class C78303f {
    /* renamed from: f */
    public static final void m245971f(boolean z14, @NotNull final AbstractC31158c icon, @NotNull final String text, @NotNull final InterfaceC53426d3<Boolean> shouldDiscoverAnimationPlay, @NotNull final Function0<Unit> onFinish, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        boolean z15;
        int i16;
        int iM279789toArgb8_81llA;
        final boolean z16;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(shouldDiscoverAnimationPlay, "shouldDiscoverAnimationPlay");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1089412314);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            z15 = z14;
        } else if ((i14 & 6) == 0) {
            z15 = z14;
            i16 = (interfaceC3048aMo12172C.mo12274v(z15) ? 4 : 2) | i14;
        } else {
            z15 = z14;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(icon) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(text) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(shouldDiscoverAnimationPlay) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onFinish) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z16 = z15;
        } else {
            boolean z17 = i17 != 0 ? false : z15;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1089412314, i16, -1, "com.eg.shareduicomponents.tabitem.DiscoverTabAnimationIcon (TabItem.kt:122)");
            }
            InterfaceC86940i interfaceC86940iM272911r = C86946o.m272911r(InterfaceC86942k.f.m272878a(InterfaceC86942k.f.m272879b("https://ewe-assets.s3.amazonaws.com/mad-service/discover/launch_discover_tab_animation.json")), null, null, null, null, null, interfaceC3048aMo12172C, 6, 62);
            InterfaceC86937f interfaceC86937fM272778c = C86932a.m272778c(m245972g(interfaceC86940iM272911r), true, false, false, null, 0.0f, 3, null, false, false, interfaceC3048aMo12172C, 1572912, 956);
            Integer num = InterfaceC8626k0.f43677a;
            if (z17) {
                interfaceC3048aMo12172C.mo12271u(-1362835777);
                iM279789toArgb8_81llA = ColorKt.m279789toArgb8_81llA(C18516a.f60310a.m47835po(interfaceC3048aMo12172C, C18516a.f60311b));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1362833473);
                iM279789toArgb8_81llA = ColorKt.m279789toArgb8_81llA(C18516a.f60310a.m47861qo(interfaceC3048aMo12172C, C18516a.f60311b));
                interfaceC3048aMo12172C.mo12262r();
            }
            C86943l c86943lM272887b = C86944m.m272887b(new C86945n[]{C86944m.m272888c(num, Integer.valueOf(iM279789toArgb8_81llA), new String[]{"**"}, interfaceC3048aMo12172C, 6)}, interfaceC3048aMo12172C, C86945n.f359106d);
            if (shouldDiscoverAnimationPlay.getValue().booleanValue()) {
                interfaceC3048aMo12172C.mo12271u(701962523);
                if (m245973h(interfaceC86937fM272778c) <= 0.0f || m245973h(interfaceC86937fM272778c) >= 1.0f) {
                    interfaceC3048aMo12172C.mo12271u(702015626);
                    if (m245973h(interfaceC86937fM272778c) >= 1.0f) {
                        onFinish.invoke();
                    }
                    m245978m(text, icon, text, z17, false, onClick, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | 24576 | (i16 & 112) | (i16 & 896) | ((i16 << 9) & 7168) | (i16 & 458752), 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(702370762);
                    C8619h c8619hM245972g = m245972g(interfaceC86940iM272911r);
                    float fM245973h = m245973h(interfaceC86937fM272778c);
                    int i18 = ((i16 >> 15) & 14) | (C86943l.f359095j << 6) | ((i16 << 6) & 57344) | ((i16 << 15) & 458752);
                    boolean z18 = z17;
                    m245975j(onClick, c8619hM245972g, c86943lM272887b, fM245973h, text, z18, interfaceC3048aMo12172C, i18);
                    z17 = z18;
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(702698153);
                m245978m(text, icon, text, z17, false, onClick, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | 24576 | (i16 & 112) | (i16 & 896) | ((i16 << 9) & 7168) | (i16 & 458752), 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            z16 = z17;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vs2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78303f.m245974i(z16, icon, text, shouldDiscoverAnimationPlay, onFinish, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final C8619h m245972g(InterfaceC86940i interfaceC86940i) {
        return interfaceC86940i.getValue();
    }

    /* renamed from: h */
    public static final float m245973h(InterfaceC86937f interfaceC86937f) {
        return interfaceC86937f.getValue().floatValue();
    }

    /* renamed from: i */
    public static final Unit m245974i(boolean z14, AbstractC31158c abstractC31158c, String str, InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m245971f(z14, abstractC31158c, str, interfaceC53426d3, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m245975j(final Function0<Unit> function0, final C8619h c8619h, final C86943l c86943l, final float f14, final String str, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-348126568);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c8619h) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c86943l) : interfaceC3048aMo12172C.mo12203Q(c86943l) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-348126568, i15, -1, "com.eg.shareduicomponents.tabitem.DiscoverTabGlobeAnimation (TabItem.kt:181)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8471d(C2043r1.m7571f(C2043r1.m7569d(companion, 0.0f, 1, null), 0.0f, 1, null), false, null, null, function0, 7, null), "DiscoverTabGlobeAnimationContainer");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7563G(companion, null, false, 3, null), "DiscoverTabGlobeAnimation");
            interfaceC3048aMo12172C.mo12271u(-65901071);
            boolean z15 = (i15 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: vs2.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(C78303f.m245976k(f14));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = i15;
            C86936e.m272834b(c8619h, (Function0) objMo12199O, modifierM15206a2, false, false, false, null, false, c86943l, null, null, true, null, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 384 | (C86943l.f359095j << 24) | ((i15 << 18) & 234881024), 48, 5880);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C18465v0.m46468a(str, new AbstractC52073a.a(null, z14 ? EnumC52075c.f208134e : EnumC52075c.f208143n, 0, null, 13, null), C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "TabItemText"), 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 12) & 14) | (AbstractC52073a.a.f208125f << 3), 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vs2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78303f.m245977l(function0, c8619h, c86943l, f14, str, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m245977l(Function0 function0, C8619h c8619h, C86943l c86943l, float f14, String str, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245975j(function0, c8619h, c86943l, f14, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b4  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m245978m(@org.jetbrains.annotations.NotNull final java.lang.String r32, @org.jetbrains.annotations.NotNull final p275h1.AbstractC31158c r33, @org.jetbrains.annotations.NotNull final java.lang.String r34, boolean r35, boolean r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vs2.C78303f.m245978m(java.lang.String, h1.c, java.lang.String, boolean, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m245979n(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241451g());
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m245980o(String str, AbstractC31158c abstractC31158c, String str2, boolean z14, boolean z15, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m245978m(str, abstractC31158c, str2, z14, z15, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final float m245976k(float f14) {
        return f14;
    }
}
