package com.expedia.bookings.androidcommon.composer;

import androidx.compose.foundation.C2654u;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.OneIdentityPreAnnouncementBannerAction;
import com.expedia.bookings.androidcommon.composer.OneIdentityAnnouncementBannerComposer;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.OneIdentityPreAnnouncementBannerItem;
import com.expediagroup.egds.components.core.composables.C18432h;
import db3.C21571b;
import db3.C21584o;
import db3.EGDSColorTheme;
import eb3.C24469a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qr1.C62963h;
import wb3.AbstractC79138a;
import wb3.AbstractC79142e;
import wb3.EGDSBannerLink;
import wb3.EnumC79139b;
import wb3.EnumC79141d;

/* compiled from: OneIdentityAnnouncementBannerComposer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0015¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/OneIdentityAnnouncementBannerComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/OneIdentityPreAnnouncementBannerItem;", "<init>", "()V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/OneIdentityPreAnnouncementBannerItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class OneIdentityAnnouncementBannerComposer extends AbstractBlockComposer<OneIdentityPreAnnouncementBannerItem> {
    public static final int $stable = 0;

    /* compiled from: OneIdentityAnnouncementBannerComposer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.androidcommon.composer.OneIdentityAnnouncementBannerComposer$Content$1 */
    public static final class C101001 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ OneIdentityPreAnnouncementBannerItem $block;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function1<Object, Unit> $onAction;

        public C101001(OneIdentityPreAnnouncementBannerItem oneIdentityPreAnnouncementBannerItem, Modifier modifier, Function1<Object, Unit> function1) {
            this.$block = oneIdentityPreAnnouncementBannerItem;
            this.$modifier = modifier;
            this.$onAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, OneIdentityPreAnnouncementBannerItem oneIdentityPreAnnouncementBannerItem) {
            function1.invoke(new OneIdentityPreAnnouncementBannerAction(oneIdentityPreAnnouncementBannerItem.getBannerLinkUri(), oneIdentityPreAnnouncementBannerItem.getAnalytics()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            AbstractC79138a.Link link;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1399417148, i14, -1, "com.expedia.bookings.androidcommon.composer.OneIdentityAnnouncementBannerComposer.Content.<anonymous> (OneIdentityAnnouncementBannerComposer.kt:42)");
            }
            String title = this.$block.getTitle();
            String title2 = (title == null || title.length() == 0) ? null : this.$block.getTitle();
            String body = this.$block.getBody();
            String body2 = (body == null || body.length() == 0) ? null : this.$block.getBody();
            String icon = this.$block.getIcon();
            interfaceC3048a.mo12271u(597578882);
            Integer numM195972m = icon == null ? null : C62963h.m195972m(icon, null, interfaceC3048a, 0, 1);
            interfaceC3048a.mo12262r();
            String bannerLinkText = this.$block.getBannerLinkText();
            interfaceC3048a.mo12271u(597581288);
            if (bannerLinkText == null) {
                link = null;
            } else {
                final Function1<Object, Unit> function1 = this.$onAction;
                final OneIdentityPreAnnouncementBannerItem oneIdentityPreAnnouncementBannerItem = this.$block;
                interfaceC3048a.mo12271u(1079114783);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12268t(oneIdentityPreAnnouncementBannerItem);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.composer.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OneIdentityAnnouncementBannerComposer.C101001.invoke$lambda$2$lambda$1$lambda$0(function1, oneIdentityPreAnnouncementBannerItem);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                link = new AbstractC79138a.Link(new EGDSBannerLink(bannerLinkText, (Function0) objMo12199O));
            }
            interfaceC3048a.mo12262r();
            C18432h.m45947j(this.$modifier, new AbstractC79142e.b(EnumC79139b.f325966e), title2, body2, numM195972m, link, EnumC79141d.f325972e, interfaceC3048a, (AbstractC79142e.b.f325980c << 3) | 1572864, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((OneIdentityPreAnnouncementBannerItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull OneIdentityPreAnnouncementBannerItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        EGDSColorTheme eGDSColorThemeM63419a;
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-1225748331);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1225748331, i14, -1, "com.expedia.bookings.androidcommon.composer.OneIdentityAnnouncementBannerComposer.Content (OneIdentityAnnouncementBannerComposer.kt:31)");
        }
        interfaceC3048a.mo12271u(456375889);
        if (!block.isAlternativeTheme()) {
            eGDSColorThemeM63419a = null;
        } else if (C2654u.m10476a(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(1262815804);
            eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1262870395);
            eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        EGDSColorTheme eGDSColorTheme = eGDSColorThemeM63419a;
        interfaceC3048a.mo12262r();
        C24469a.m72287a(eGDSColorTheme, null, false, C76975c.m241308e(1399417148, true, new C101001(block, modifier, onAction), interfaceC3048a, 54), interfaceC3048a, 3072, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
