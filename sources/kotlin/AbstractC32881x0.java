package kotlin;

import br2.C6916a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.AbstractC32873v0;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilterButtonTrigger;
import p813zj.ShoppingSortAndFilterFooter;
import p813zj.ShoppingSortAndFilterSection;
import p813zj.UiToolbar;

/* compiled from: QuickAccessFilterPillData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\t\n\u000b\u0006B\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, m122960d2 = {"Lhr2/x0;", "", "Lhr2/v0;", "quickFilterAnalytics", "<init>", "(Lhr2/v0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lhr2/v0;", "()Lhr2/v0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lhr2/x0$a;", "Lhr2/x0$b;", "Lhr2/x0$c;", "Lhr2/x0$d;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hr2.x0 */
/* loaded from: classes2.dex */
public abstract class AbstractC32881x0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final AbstractC32873v0 quickFilterAnalytics;

    /* compiled from: QuickAccessFilterPillData.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B_\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u0017\u0010 R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b\u0013\u0010\"R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0015\u0010#\u001a\u0004\b\u001b\u0010$¨\u0006%"}, m122960d2 = {"Lhr2/x0$a;", "Lhr2/x0;", "Lzj/fd;", "toolbar", "Lzj/m8$m;", "suggestionsTitle", "", "Lzj/m8$l;", "suggestions", "Lzj/m8$n;", "input", "Lzj/m8$b;", "button", "", "showBetaMessaging", "Lhr2/v0$b;", "quickFilterAnalytics", "<init>", "(Lzj/fd;Lzj/m8$m;Ljava/util/List;Lzj/m8$n;Lzj/m8$b;ZLhr2/v0$b;)V", "b", "Lzj/fd;", "g", "()Lzj/fd;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzj/m8$m;", PhoneLaunchActivity.TAG, "()Lzj/m8$m;", "d", "Ljava/util/List;", "e", "()Ljava/util/List;", "Lzj/m8$n;", "()Lzj/m8$n;", "Lzj/m8$b;", "()Lzj/m8$b;", "Z", "()Z", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.x0$a */
    public static final class a extends AbstractC32881x0 {

        /* renamed from: b, reason: from kotlin metadata */
        public final UiToolbar toolbar;

        /* renamed from: c, reason: from kotlin metadata */
        public final ShoppingSortAndFilterButtonTrigger.SuggestionTitle suggestionsTitle;

        /* renamed from: d, reason: from kotlin metadata */
        public final List<ShoppingSortAndFilterButtonTrigger.Suggestion> suggestions;

        /* renamed from: e, reason: from kotlin metadata */
        public final ShoppingSortAndFilterButtonTrigger.TextInput input;

        /* renamed from: f, reason: from kotlin metadata */
        public final ShoppingSortAndFilterButtonTrigger.ApplyAction button;

        /* renamed from: g, reason: from kotlin metadata */
        public final boolean showBetaMessaging;

        public a() {
            this(null, null, null, null, null, false, null, 127, null);
        }

        /* renamed from: b, reason: from getter */
        public final ShoppingSortAndFilterButtonTrigger.ApplyAction getButton() {
            return this.button;
        }

        /* renamed from: c, reason: from getter */
        public final ShoppingSortAndFilterButtonTrigger.TextInput getInput() {
            return this.input;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getShowBetaMessaging() {
            return this.showBetaMessaging;
        }

        /* renamed from: e */
        public final List<ShoppingSortAndFilterButtonTrigger.Suggestion> m97606e() {
            return this.suggestions;
        }

        /* renamed from: f, reason: from getter */
        public final ShoppingSortAndFilterButtonTrigger.SuggestionTitle getSuggestionsTitle() {
            return this.suggestionsTitle;
        }

        /* renamed from: g, reason: from getter */
        public final UiToolbar getToolbar() {
            return this.toolbar;
        }

        public /* synthetic */ a(UiToolbar c87585fd, ShoppingSortAndFilterButtonTrigger.SuggestionTitle mVar, List list, ShoppingSortAndFilterButtonTrigger.TextInput nVar, ShoppingSortAndFilterButtonTrigger.ApplyAction bVar, boolean z14, AbstractC32873v0.b bVar2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : c87585fd, (i14 & 2) != 0 ? null : mVar, (i14 & 4) != 0 ? C41063f.m123527n() : list, (i14 & 8) != 0 ? null : nVar, (i14 & 16) != 0 ? null : bVar, (i14 & 32) != 0 ? false : z14, (i14 & 64) != 0 ? null : bVar2);
        }

        public a(UiToolbar c87585fd, ShoppingSortAndFilterButtonTrigger.SuggestionTitle mVar, List<ShoppingSortAndFilterButtonTrigger.Suggestion> list, ShoppingSortAndFilterButtonTrigger.TextInput nVar, ShoppingSortAndFilterButtonTrigger.ApplyAction bVar, boolean z14, AbstractC32873v0.b bVar2) {
            super(bVar2, null);
            this.toolbar = c87585fd;
            this.suggestionsTitle = mVar;
            this.suggestions = list;
            this.input = nVar;
            this.button = bVar;
            this.showBetaMessaging = z14;
        }
    }

    /* compiled from: QuickAccessFilterPillData.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lhr2/x0$b;", "Lhr2/x0;", "Lhr2/v0$b;", "quickFilterAnalytics", "<init>", "(Lhr2/v0$b;)V", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.x0$b */
    public static final class b extends AbstractC32881x0 {
        public b(AbstractC32873v0.b bVar) {
            super(bVar, null);
        }
    }

    /* compiled from: QuickAccessFilterPillData.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BQ\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Lhr2/x0$c;", "Lhr2/x0;", "Lzj/fd;", "toolbar", "", "Lzj/pa;", "filters", "Lhr2/v0$b;", "quickFilterAnalytics", "Lzj/fa;", "quickFilterFooter", "", "quickFilterIndex", "", "id", "<init>", "(Lzj/fd;Ljava/util/List;Lhr2/v0$b;Lzj/fa;Ljava/lang/Integer;Ljava/lang/String;)V", "b", "Lzj/fd;", PhoneLaunchActivity.TAG, "()Lzj/fd;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "d", "Lzj/fa;", "()Lzj/fa;", "e", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Ljava/lang/String;", "()Ljava/lang/String;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.x0$c */
    public static final class c extends AbstractC32881x0 {

        /* renamed from: b, reason: from kotlin metadata */
        public final UiToolbar toolbar;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<ShoppingSortAndFilterSection> filters;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final ShoppingSortAndFilterFooter quickFilterFooter;

        /* renamed from: e, reason: from kotlin metadata */
        public final Integer quickFilterIndex;

        /* renamed from: f, reason: from kotlin metadata */
        public final String id;

        public c() {
            this(null, null, null, null, null, null, 63, null);
        }

        @NotNull
        /* renamed from: b */
        public final List<ShoppingSortAndFilterSection> m97609b() {
            return this.filters;
        }

        /* renamed from: c, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final ShoppingSortAndFilterFooter getQuickFilterFooter() {
            return this.quickFilterFooter;
        }

        /* renamed from: e, reason: from getter */
        public final Integer getQuickFilterIndex() {
            return this.quickFilterIndex;
        }

        /* renamed from: f, reason: from getter */
        public final UiToolbar getToolbar() {
            return this.toolbar;
        }

        public /* synthetic */ c(UiToolbar c87585fd, List list, AbstractC32873v0.b bVar, ShoppingSortAndFilterFooter c87582fa, Integer num, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : c87585fd, (i14 & 2) != 0 ? C41063f.m123527n() : list, (i14 & 4) != 0 ? null : bVar, (i14 & 8) != 0 ? C6916a.m29701a() : c87582fa, (i14 & 16) != 0 ? null : num, (i14 & 32) != 0 ? null : str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(UiToolbar c87585fd, @NotNull List<ShoppingSortAndFilterSection> filters, AbstractC32873v0.b bVar, @NotNull ShoppingSortAndFilterFooter quickFilterFooter, Integer num, String str) {
            super(bVar, null);
            Intrinsics.checkNotNullParameter(filters, "filters");
            Intrinsics.checkNotNullParameter(quickFilterFooter, "quickFilterFooter");
            this.toolbar = c87585fd;
            this.filters = filters;
            this.quickFilterFooter = quickFilterFooter;
            this.quickFilterIndex = num;
            this.id = str;
        }
    }

    /* compiled from: QuickAccessFilterPillData.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\n\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lhr2/x0$d;", "Lhr2/x0;", "", "id", "value", "Lhr2/v0$a;", "quickFilterAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lhr2/v0$a;)V", "b", "Ljava/lang/String;", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.x0$d */
    public static final class d extends AbstractC32881x0 {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String id;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String id4, @NotNull String value, AbstractC32873v0.a aVar) {
            super(aVar, null);
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(value, "value");
            this.id = id4;
            this.value = value;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    public /* synthetic */ AbstractC32881x0(AbstractC32873v0 abstractC32873v0, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC32873v0);
    }

    /* renamed from: a, reason: from getter */
    public final AbstractC32873v0 getQuickFilterAnalytics() {
        return this.quickFilterAnalytics;
    }

    public AbstractC32881x0(AbstractC32873v0 abstractC32873v0) {
        this.quickFilterAnalytics = abstractC32873v0;
    }
}
