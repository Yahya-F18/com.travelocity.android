package rw1;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.customerprofile.C9139R;
import java.util.Map;
import kotlin.C88668j0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import md0.ox4;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import tm.UniversalProfileAccountManagementSettings;
import tm.UniversalProfileLegal;
import tm.UniversalProfileLoginInformationSettings;
import tm.UniversalProfilePreferences;

/* compiled from: ProfileSettingsComposableSource.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lrw1/v;", "Lrw1/w;", "<init>", "()V", "", "title", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "navOnClick", "d", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ltm/x9;", "loginInformation", "Lrw1/f;", "handler", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltm/x9;Lrw1/f;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Ltm/lb;", "preferences", "Lrw1/c0;", "", "Lmd0/ox4;", "cardMap", "e", "(Ltm/lb;Lrw1/c0;Ljava/util/Map;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Ltm/q9;", "legal", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltm/q9;Lrw1/c0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Ltm/d0;", "managementSettings", "b", "(Ltm/d0;Lrw1/c0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw1.v */
/* loaded from: classes18.dex */
public final class C66137v implements InterfaceC66139w {

    /* renamed from: a */
    @NotNull
    public static final C66137v f265599a = new C66137v();

    @Override // rw1.InterfaceC66139w
    /* renamed from: a */
    public void mo207403a(@NotNull UniversalProfileLoginInformationSettings loginInformation, @NotNull InterfaceC66105f handler, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(loginInformation, "loginInformation");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(-798230576);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-798230576, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.ProfileSettingsComposableProvider.ProvideLoginInformation (ProfileSettingsComposableSource.kt:70)");
        }
        C66111i.m207328c(loginInformation, handler, modifier, interfaceC3048a, i14 & 1022);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // rw1.InterfaceC66139w
    /* renamed from: b */
    public void mo207404b(@NotNull UniversalProfileAccountManagementSettings managementSettings, @NotNull InterfaceC66100c0 handler, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(managementSettings, "managementSettings");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(899396401);
        if (C3049b.m12463J()) {
            C3049b.m12472S(899396401, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.ProfileSettingsComposableProvider.ProvideManagementSettings (ProfileSettingsComposableSource.kt:100)");
        }
        C66135u.m207398v(managementSettings, handler, modifier, interfaceC3048a, i14 & 1022);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // rw1.InterfaceC66139w
    /* renamed from: c */
    public void mo207405c(@NotNull UniversalProfileLegal legal, @NotNull InterfaceC66100c0 handler, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(legal, "legal");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(479197118);
        if (C3049b.m12463J()) {
            C3049b.m12472S(479197118, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.ProfileSettingsComposableProvider.ProvideLegal (ProfileSettingsComposableSource.kt:91)");
        }
        C66103e.m207322c(legal, handler, modifier, interfaceC3048a, i14 & 1022);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // rw1.InterfaceC66139w
    /* renamed from: d */
    public void mo207406d(@NotNull String title, @NotNull Modifier modifier, @NotNull Function0<Unit> navOnClick, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(navOnClick, "navOnClick");
        interfaceC3048a.mo12271u(142172931);
        if (C3049b.m12463J()) {
            C3049b.m12472S(142172931, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.ProfileSettingsComposableProvider.ProvideTitle (ProfileSettingsComposableSource.kt:55)");
        }
        int i15 = (i14 & 896) | 6;
        int i16 = i14 << 9;
        C88668j0.m278594b(EnumC54971t.f217475e, C71330i.m223057b(C9139R.string.back_button, interfaceC3048a, 0), navOnClick, title, modifier, interfaceC3048a, i15 | (i16 & 7168) | (i16 & 57344), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // rw1.InterfaceC66139w
    /* renamed from: e */
    public void mo207407e(@NotNull UniversalProfilePreferences preferences, @NotNull InterfaceC66100c0 handler, @NotNull Map<ox4, String> cardMap, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(cardMap, "cardMap");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(2047315888);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2047315888, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.ProfileSettingsComposableProvider.ProvidePreferences (ProfileSettingsComposableSource.kt:82)");
        }
        C66145z.m207429c(preferences, handler, cardMap, modifier, interfaceC3048a, i14 & 8190, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
