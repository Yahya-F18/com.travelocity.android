package hy2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m01.Event;
import m01.Experience;
import m01.FormLinkSelected;
import org.jetbrains.annotations.NotNull;
import t01.Form;
import t01.FormPresented;

/* compiled from: RomieTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\f\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\u000b\"\u001a\u0010\u0010\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0012\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, m122960d2 = {"", "type", "Lt01/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Lt01/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lt01/d;", "prompt", CarouselElement.JSON_PROPERTY_CAROUSEL_TYPE, "Lm01/d;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;)Lm01/d;", "b", "Lm01/d;", "e", "()Lm01/d;", "romieBannerInteraction", "d", "aiAgentBannerInteraction", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hy2.w2 */
/* loaded from: classes2.dex */
public final class C33379w2 {

    /* renamed from: a */
    @NotNull
    public static final FormLinkSelected f125852a = new FormLinkSelected(new Event(null, "romie", null, null, "romie.home.banner", 13, null), new Experience("home", null), null, null, 12, null);

    /* renamed from: b */
    @NotNull
    public static final FormLinkSelected f125853b = new FormLinkSelected(new Event(null, "aiagent", null, null, "aiagent.home.banner", 13, null), new Experience("home", null), null, null, 12, null);

    @NotNull
    /* renamed from: a */
    public static final FormPresented m98849a() {
        return new FormPresented(new t01.Event(null, "aiagent", null, null, "aiagent.home.shown", 13, null), new t01.Experience("home", "AI Agent Entry Card Shown"), new Form("aiagent", String.valueOf(UUID.randomUUID())), null, 8, null);
    }

    @NotNull
    /* renamed from: b */
    public static final FormLinkSelected m98850b(String str, @NotNull String carouselType) {
        Intrinsics.checkNotNullParameter(carouselType, "carouselType");
        return new FormLinkSelected(new Event(null, "aiagent", null, null, "aiagent.home.entryPrompt." + carouselType, 13, null), new Experience("home", str), null, null, 12, null);
    }

    @NotNull
    /* renamed from: c */
    public static final FormPresented m98851c(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new FormPresented(new t01.Event(null, "romie", null, null, "romie.home.shown", 13, null), new t01.Experience("home", "Romie Entry Card Shown - " + type), new Form("romie", String.valueOf(UUID.randomUUID())), null, 8, null);
    }

    @NotNull
    /* renamed from: d */
    public static final FormLinkSelected m98852d() {
        return f125853b;
    }

    @NotNull
    /* renamed from: e */
    public static final FormLinkSelected m98853e() {
        return f125852a;
    }

    @NotNull
    /* renamed from: f */
    public static final FormLinkSelected m98854f(String str, @NotNull String carouselType) {
        Intrinsics.checkNotNullParameter(carouselType, "carouselType");
        return new FormLinkSelected(new Event(null, "romie", null, null, "romie.home.entryPrompt." + carouselType, 13, null), new Experience("home", str), null, null, 12, null);
    }
}
