package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchIntentInput.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0018R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001d"}, m122960d2 = {"Lmd0/v73;", "", "Lma/w0;", "", "Lmd0/zw1;", "interests", "", "semDtl", "semdtl", "theme", "userIntent", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.v73, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class SearchIntentInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<InterestInput>> interests;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> semDtl;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> semdtl;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> theme;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> userIntent;

    public SearchIntentInput() {
        this(null, null, null, null, null, 31, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<InterestInput>> m161037a() {
        return this.interests;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m161038b() {
        return this.semDtl;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m161039c() {
        return this.semdtl;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m161040d() {
        return this.theme;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m161041e() {
        return this.userIntent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchIntentInput)) {
            return false;
        }
        SearchIntentInput searchIntentInput = (SearchIntentInput) other;
        return Intrinsics.m123810e(this.interests, searchIntentInput.interests) && Intrinsics.m123810e(this.semDtl, searchIntentInput.semDtl) && Intrinsics.m123810e(this.semdtl, searchIntentInput.semdtl) && Intrinsics.m123810e(this.theme, searchIntentInput.theme) && Intrinsics.m123810e(this.userIntent, searchIntentInput.userIntent);
    }

    public int hashCode() {
        return (((((((this.interests.hashCode() * 31) + this.semDtl.hashCode()) * 31) + this.semdtl.hashCode()) * 31) + this.theme.hashCode()) * 31) + this.userIntent.hashCode();
    }

    @NotNull
    public String toString() {
        return "SearchIntentInput(interests=" + this.interests + ", semDtl=" + this.semDtl + ", semdtl=" + this.semdtl + ", theme=" + this.theme + ", userIntent=" + this.userIntent + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchIntentInput(@NotNull AbstractC46506w0<? extends List<InterestInput>> interests, @NotNull AbstractC46506w0<String> semDtl, @NotNull AbstractC46506w0<String> semdtl, @NotNull AbstractC46506w0<String> theme, @NotNull AbstractC46506w0<String> userIntent) {
        Intrinsics.checkNotNullParameter(interests, "interests");
        Intrinsics.checkNotNullParameter(semDtl, "semDtl");
        Intrinsics.checkNotNullParameter(semdtl, "semdtl");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(userIntent, "userIntent");
        this.interests = interests;
        this.semDtl = semDtl;
        this.semdtl = semdtl;
        this.theme = theme;
        this.userIntent = userIntent;
    }

    public /* synthetic */ SearchIntentInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05);
    }
}
