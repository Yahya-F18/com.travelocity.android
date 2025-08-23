package com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.helpers;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.Event;
import com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.helpers.MeasureLayoutForPlaybackKt;
import java.util.Map;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.Deprecated;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l10.EGDSSearchPlaybackFragment;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import vp2.C78202i;
import wo2.C80119k;

/* compiled from: MeasureLayoutForPlayback.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lkotlin/Function1;", "", "", "onNewHeightForCollapsedPlayback", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class MeasureLayoutForPlaybackKt {

    /* compiled from: MeasureLayoutForPlayback.kt */
    @Metadata(m122959d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"com/eg/shareduicomponents/searchtools/forms/lodging/v2/helpers/MeasureLayoutForPlaybackKt$a", "Ltz2/v;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.searchtools.forms.lodging.v2.helpers.MeasureLayoutForPlaybackKt$a */
    public static final class C9467a implements InterfaceC74590v {
        @Override // tz2.InterfaceC74590v
        public void track(Event event, String str) {
            InterfaceC74590v.a.m234667a(this, event, str);
        }

        @Override // tz2.InterfaceC74590v
        @Deprecated
        public void trackEvent(com.p063eg.clickstream.schema_v5.Event event, String str, String str2) {
            InterfaceC74590v.a.m234669c(this, event, str, str2);
        }

        @Override // tz2.InterfaceC74590v
        public void trackEvent(String str, String str2, String str3, Map<String, String> map) {
            InterfaceC74590v.a.m234670d(this, str, str2, str3, map);
        }
    }

    /* renamed from: c */
    public static final void m36986c(@NotNull final Function1<? super Integer, Unit> onNewHeightForCollapsedPlayback, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onNewHeightForCollapsedPlayback, "onNewHeightForCollapsedPlayback");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-872248708);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onNewHeightForCollapsedPlayback) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-872248708, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.helpers.MeasureLayoutForPlayback (MeasureLayoutForPlayback.kt:18)");
            }
            MeasureLayoutForPlaybackKt$MeasureLayoutForPlayback$2 measureLayoutForPlaybackKt$MeasureLayoutForPlayback$2 = new MeasureLayoutForPlaybackKt$MeasureLayoutForPlayback$2(onNewHeightForCollapsedPlayback);
            Modifier.Companion companion = Modifier.INSTANCE;
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, measureLayoutForPlaybackKt$MeasureLayoutForPlayback$2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            EGDSSearchPlaybackFragment eGDSSearchPlaybackFragmentM253100a = new C80119k().m253100a();
            C9467a c9467a = new C9467a();
            interfaceC3048aMo12172C.mo12271u(716585100);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: gq2.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MeasureLayoutForPlaybackKt.m36987d();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C78202i.m245615i(eGDSSearchPlaybackFragmentM253100a, c9467a, null, (Function0) objMo12199O, null, false, interfaceC3048aMo12172C, 3072, 52);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gq2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MeasureLayoutForPlaybackKt.m36988e(onNewHeightForCollapsedPlayback, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m36987d() {
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m36988e(Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36986c(function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
