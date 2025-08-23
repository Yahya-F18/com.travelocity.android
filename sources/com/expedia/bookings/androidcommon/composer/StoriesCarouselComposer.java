package com.expedia.bookings.androidcommon.composer;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.media3.datasource.InterfaceC4223a;
import com.expedia.bookings.androidcommon.stories.StoriesCache;
import com.expedia.bookings.androidcommon.stories.StoriesCarouselViewModel;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.StoriesCarouselItem;
import com.expedia.bookings.stories.Story;
import com.expedia.bookings.stories.StoryType;
import com.expedia.bookings.stories.WatchAll;
import com.expediagroup.egds.components.core.composables.AbstractC18442m;
import com.expediagroup.egds.components.core.composables.C18444n;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import java.util.Map;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import xt3.InterfaceC83974a;

/* compiled from: StoriesCarouselComposer.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJG\u0010\u0014\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u0011H\u0015¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/StoriesCarouselComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/StoriesCarouselItem;", "Lcom/expedia/bookings/androidcommon/stories/StoriesCache;", "cache", "Lxt3/a;", "Lcom/expedia/bookings/androidcommon/stories/StoriesCarouselViewModel;", "viewModelProvider", "<init>", "(Lcom/expedia/bookings/androidcommon/stories/StoriesCache;Lxt3/a;)V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/StoriesCarouselItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/stories/StoriesCache;", "Lxt3/a;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class StoriesCarouselComposer extends AbstractBlockComposer<StoriesCarouselItem> {
    public static final int $stable = 0;

    @NotNull
    private final StoriesCache cache;

    @NotNull
    private final InterfaceC83974a<StoriesCarouselViewModel> viewModelProvider;

    public StoriesCarouselComposer(@NotNull StoriesCache cache, @NotNull InterfaceC83974a<StoriesCarouselViewModel> viewModelProvider) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        this.cache = cache;
        this.viewModelProvider = viewModelProvider;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((StoriesCarouselItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull final StoriesCarouselItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1962533980);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1962533980, i14, -1, "com.expedia.bookings.androidcommon.composer.StoriesCarouselComposer.Content (StoriesCarouselComposer.kt:74)");
        }
        final InterfaceC4223a.a cacheDataSourceFactory = this.cache.getCacheDataSourceFactory();
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 54);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifier);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        if (interfaceC3048a.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048a.mo12250n();
        if (interfaceC3048a.mo12169B()) {
            interfaceC3048a.mo12213V(function0M14357a);
        } else {
            interfaceC3048a.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        String title = block.getTitle();
        EnumC52076d enumC52076d = EnumC52076d.f208149f;
        C18465v0.m46468a(title, new AbstractC52073a.e(enumC52076d, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.e.f208129f << 3, 60);
        Modifier.Companion companion2 = Modifier.INSTANCE;
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48120B5(interfaceC3048a, i15)), interfaceC3048a, 0);
        C18465v0.m46468a(block.getSubTitle(), new AbstractC52073a.c(enumC52076d, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
        C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48120B5(interfaceC3048a, i15)), interfaceC3048a, 0);
        LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048a, 0, 3);
        final List<StoryType> carousel = block.getCarousel();
        Modifier modifierM15206a = C3519q2.m15206a(companion2, "storiesCarousel");
        boolean z14 = true;
        boolean z15 = false;
        C18444n.m46133a(carousel.size(), modifierM15206a, 0, lazyListStateM7737c, null, new AbstractC18442m.b(z14, z15, c18518c.m48112A5(interfaceC3048a, i15), AbstractC18442m.VisibleItemsConfig.m46080b(new AbstractC18442m.VisibleItemsConfig(0, 0, 0, 0, 0, 31, null), 2, 3, 4, 0, 5, 8, null), 2, null), C76975c.m241308e(-1405270810, true, new Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.StoriesCarouselComposer$Content$1$1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a2, Integer num2) {
                invoke(interfaceC2021k, num.intValue(), interfaceC3048a2, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC2021k EGDSCarousel, int i16, InterfaceC3048a interfaceC3048a2, int i17) {
                int i18;
                Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
                if ((i17 & 48) == 0) {
                    i18 = (interfaceC3048a2.mo12283y(i16) ? 32 : 16) | i17;
                } else {
                    i18 = i17;
                }
                if ((i18 & 145) == 144 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1405270810, i18, -1, "com.expedia.bookings.androidcommon.composer.StoriesCarouselComposer.Content.<anonymous>.<anonymous> (StoriesCarouselComposer.kt:107)");
                }
                StoryType storyType = carousel.get(i16);
                if (storyType instanceof Story) {
                    interfaceC3048a2.mo12271u(-403231487);
                    StoriesCarouselComposerKt.CarouselVideoPlayer((Story) storyType, i16, cacheDataSourceFactory, this.viewModelProvider, onAction, interfaceC3048a2, i18 & 112);
                    interfaceC3048a2.mo12262r();
                } else {
                    int i19 = i18;
                    if (!(storyType instanceof WatchAll)) {
                        interfaceC3048a2.mo12271u(-403233873);
                        interfaceC3048a2.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048a2.mo12271u(384849111);
                    StoriesCarouselComposerKt.WatchAllCarouselCell(block.getWatchAll(), cacheDataSourceFactory, i16, this.viewModelProvider, onAction, interfaceC3048a2, (i19 << 3) & 896);
                    interfaceC3048a2.mo12262r();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), null, interfaceC3048a, (AbstractC18442m.b.f57332f << 15) | 1572912, 148);
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
