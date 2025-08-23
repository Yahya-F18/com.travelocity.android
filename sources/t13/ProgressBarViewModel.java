package t13;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o03.ProgressBarField;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68186k;

/* compiled from: IdentityProgressBar.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u0019\u0010\u001cR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u001f\u0010!R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b\"\u0010\u001c¨\u0006#"}, m122960d2 = {"Lt13/b;", "", "Ln0/i1;", "", "title", "indicator", "contentDescription", "", "progress", "", "Lo03/k8$a;", "states", "Lsb3/k;", "type", "<init>", "(Ln0/i1;Ln0/i1;Ln0/i1;Ln0/i1;Ljava/util/List;Ln0/i1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "e", "()Ln0/i1;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: t13.b, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class ProgressBarViewModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<String> title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<String> indicator;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<String> contentDescription;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<Float> progress;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ProgressBarField.State> states;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<EnumC68186k> type;

    public ProgressBarViewModel(@NotNull InterfaceC53449i1<String> title, @NotNull InterfaceC53449i1<String> indicator, @NotNull InterfaceC53449i1<String> contentDescription, @NotNull InterfaceC53449i1<Float> progress, @NotNull List<ProgressBarField.State> states, @NotNull InterfaceC53449i1<EnumC68186k> type) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(indicator, "indicator");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(type, "type");
        this.title = title;
        this.indicator = indicator;
        this.contentDescription = contentDescription;
        this.progress = progress;
        this.states = states;
        this.type = type;
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC53449i1<String> m223136a() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC53449i1<String> m223137b() {
        return this.indicator;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC53449i1<Float> m223138c() {
        return this.progress;
    }

    @NotNull
    /* renamed from: d */
    public final List<ProgressBarField.State> m223139d() {
        return this.states;
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC53449i1<String> m223140e() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgressBarViewModel)) {
            return false;
        }
        ProgressBarViewModel progressBarViewModel = (ProgressBarViewModel) other;
        return Intrinsics.m123810e(this.title, progressBarViewModel.title) && Intrinsics.m123810e(this.indicator, progressBarViewModel.indicator) && Intrinsics.m123810e(this.contentDescription, progressBarViewModel.contentDescription) && Intrinsics.m123810e(this.progress, progressBarViewModel.progress) && Intrinsics.m123810e(this.states, progressBarViewModel.states) && Intrinsics.m123810e(this.type, progressBarViewModel.type);
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC53449i1<EnumC68186k> m223141f() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((this.title.hashCode() * 31) + this.indicator.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + this.progress.hashCode()) * 31) + this.states.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProgressBarViewModel(title=" + this.title + ", indicator=" + this.indicator + ", contentDescription=" + this.contentDescription + ", progress=" + this.progress + ", states=" + this.states + ", type=" + this.type + ")";
    }
}
