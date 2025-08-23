package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OptionalContextInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001a\u0010\u0017R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, m122960d2 = {"Lmd0/cj2;", "", "Lma/w0;", "", "dropdownView", "isDarkMode", "messageCountEnabled", "pushEnabled", "Lmd0/dr3;", "tripInfo", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.cj2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class OptionalContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> dropdownView;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> isDarkMode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> messageCountEnabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> pushEnabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripInfoContextInput> tripInfo;

    public OptionalContextInput() {
        this(null, null, null, null, null, 31, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<Boolean> m148347a() {
        return this.dropdownView;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<Boolean> m148348b() {
        return this.messageCountEnabled;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<Boolean> m148349c() {
        return this.pushEnabled;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<TripInfoContextInput> m148350d() {
        return this.tripInfo;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<Boolean> m148351e() {
        return this.isDarkMode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OptionalContextInput)) {
            return false;
        }
        OptionalContextInput optionalContextInput = (OptionalContextInput) other;
        return Intrinsics.m123810e(this.dropdownView, optionalContextInput.dropdownView) && Intrinsics.m123810e(this.isDarkMode, optionalContextInput.isDarkMode) && Intrinsics.m123810e(this.messageCountEnabled, optionalContextInput.messageCountEnabled) && Intrinsics.m123810e(this.pushEnabled, optionalContextInput.pushEnabled) && Intrinsics.m123810e(this.tripInfo, optionalContextInput.tripInfo);
    }

    public int hashCode() {
        return (((((((this.dropdownView.hashCode() * 31) + this.isDarkMode.hashCode()) * 31) + this.messageCountEnabled.hashCode()) * 31) + this.pushEnabled.hashCode()) * 31) + this.tripInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "OptionalContextInput(dropdownView=" + this.dropdownView + ", isDarkMode=" + this.isDarkMode + ", messageCountEnabled=" + this.messageCountEnabled + ", pushEnabled=" + this.pushEnabled + ", tripInfo=" + this.tripInfo + ")";
    }

    public OptionalContextInput(@NotNull AbstractC46506w0<Boolean> dropdownView, @NotNull AbstractC46506w0<Boolean> isDarkMode, @NotNull AbstractC46506w0<Boolean> messageCountEnabled, @NotNull AbstractC46506w0<Boolean> pushEnabled, @NotNull AbstractC46506w0<TripInfoContextInput> tripInfo) {
        Intrinsics.checkNotNullParameter(dropdownView, "dropdownView");
        Intrinsics.checkNotNullParameter(isDarkMode, "isDarkMode");
        Intrinsics.checkNotNullParameter(messageCountEnabled, "messageCountEnabled");
        Intrinsics.checkNotNullParameter(pushEnabled, "pushEnabled");
        Intrinsics.checkNotNullParameter(tripInfo, "tripInfo");
        this.dropdownView = dropdownView;
        this.isDarkMode = isDarkMode;
        this.messageCountEnabled = messageCountEnabled;
        this.pushEnabled = pushEnabled;
        this.tripInfo = tripInfo;
    }

    public /* synthetic */ OptionalContextInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05);
    }
}
