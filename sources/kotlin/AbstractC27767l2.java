package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s00.SearchLocationItemWithLinkFragment;

/* compiled from: TypeaheadAction.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lfp2/l2;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "b", "Lfp2/l2$a;", "Lfp2/l2$b;", "Lfp2/l2$c;", "Lfp2/l2$d;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fp2.l2 */
/* loaded from: classes2.dex */
public abstract class AbstractC27767l2 {

    /* compiled from: TypeaheadAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lfp2/l2$a;", "Lfp2/l2;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "selectedSuggestions", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp2.l2$a */
    public static final class a extends AbstractC27767l2 {

        /* renamed from: a, reason: from kotlin metadata */
        public final SuggestionV4 selectedSuggestions;

        public a(SuggestionV4 suggestionV4) {
            super(null);
            this.selectedSuggestions = suggestionV4;
        }

        /* renamed from: a, reason: from getter */
        public final SuggestionV4 getSelectedSuggestions() {
            return this.selectedSuggestions;
        }
    }

    /* compiled from: TypeaheadAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lfp2/l2$b;", "Lfp2/l2;", "Ls00/b0$c;", "linkData", "<init>", "(Ls00/b0$c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ls00/b0$c;", "()Ls00/b0$c;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp2.l2$b */
    public static final class b extends AbstractC27767l2 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final SearchLocationItemWithLinkFragment.Link linkData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull SearchLocationItemWithLinkFragment.Link linkData) {
            super(null);
            Intrinsics.checkNotNullParameter(linkData, "linkData");
            this.linkData = linkData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchLocationItemWithLinkFragment.Link getLinkData() {
            return this.linkData;
        }
    }

    /* compiled from: TypeaheadAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lfp2/l2$c;", "Lfp2/l2;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp2.l2$c */
    public static final /* data */ class c extends AbstractC27767l2 {

        /* renamed from: a */
        @NotNull
        public static final c f102664a = new c();

        public c() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return -873264728;
        }

        @NotNull
        public String toString() {
            return "MyLocationSelected";
        }
    }

    /* compiled from: TypeaheadAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lfp2/l2$d;", "Lfp2/l2;", "", "isQueryEmpty", "<init>", "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp2.l2$d */
    public static final class d extends AbstractC27767l2 {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean isQueryEmpty;

        public d(boolean z14) {
            super(null);
            this.isQueryEmpty = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getIsQueryEmpty() {
            return this.isQueryEmpty;
        }
    }

    public /* synthetic */ AbstractC27767l2(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC27767l2() {
    }
}
