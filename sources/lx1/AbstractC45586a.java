package lx1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.Suggestion;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: DealsTypeaheadAction.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Llx1/a;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Llx1/a$a;", "Llx1/a$b;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lx1.a */
/* loaded from: classes18.dex */
public abstract class AbstractC45586a {

    /* compiled from: DealsTypeaheadAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Llx1/a$a;", "Llx1/a;", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;", "selectedSuggestions", "<init>", "(Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;", "()Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lx1.a$a */
    public static final class a extends AbstractC45586a {

        /* renamed from: a, reason: from kotlin metadata */
        public final Suggestion selectedSuggestions;

        public a(Suggestion suggestion) {
            super(null);
            this.selectedSuggestions = suggestion;
        }

        /* renamed from: a, reason: from getter */
        public final Suggestion getSelectedSuggestions() {
            return this.selectedSuggestions;
        }
    }

    /* compiled from: DealsTypeaheadAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0003\u0010\b¨\u0006\t"}, m122960d2 = {"Llx1/a$b;", "Llx1/a;", "", "isQueryEmpty", "<init>", "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lx1.a$b */
    public static final class b extends AbstractC45586a {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean isQueryEmpty;

        public b(boolean z14) {
            super(null);
            this.isQueryEmpty = z14;
        }
    }

    public /* synthetic */ AbstractC45586a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC45586a() {
    }
}
