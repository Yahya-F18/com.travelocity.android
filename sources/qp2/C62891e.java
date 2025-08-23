package qp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GooglePlacesRepository.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\r"}, m122960d2 = {"Lqp2/e;", "", "Lqp2/d;", "googlePlacesDataSource", "<init>", "(Lqp2/d;)V", "", "query", "", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqp2/d;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qp2.e */
/* loaded from: classes2.dex */
public final class C62891e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C62890d googlePlacesDataSource;

    public C62891e(@NotNull C62890d googlePlacesDataSource) {
        Intrinsics.checkNotNullParameter(googlePlacesDataSource, "googlePlacesDataSource");
        this.googlePlacesDataSource = googlePlacesDataSource;
    }

    /* renamed from: a */
    public final Object m195810a(@NotNull String str, @NotNull Continuation<? super List<SuggestionV4>> continuation) {
        return this.googlePlacesDataSource.m195809a(str, continuation);
    }
}
