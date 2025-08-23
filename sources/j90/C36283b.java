package j90;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import i90.SharedUIAndroid_TripItemCommentsAndVotesQuery;
import java.io.IOException;
import java.util.List;
import k90.C38887a0;
import k90.C38907f0;
import k90.C38946q;
import k90.TripsUIComments;
import k90.TripsUICommentsAndVotesFailureResponse;
import k90.TripsUICommentsAndVotesTabs;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_TripItemCommentsAndVotesQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lj90/b;", "Lma/a;", "Li90/a$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Li90/a$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Li90/a$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j90.b */
/* loaded from: classes16.dex */
public final class C36283b implements InterfaceC46460a<SharedUIAndroid_TripItemCommentsAndVotesQuery.TripItemCommentsAndVotes> {

    /* renamed from: a */
    @NotNull
    public static final C36283b f139245a = new C36283b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f139247c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SharedUIAndroid_TripItemCommentsAndVotesQuery.TripItemCommentsAndVotes fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        TripsUIComments tripsUICommentsFromJson;
        TripsUICommentsAndVotesTabs tripsUICommentsAndVotesTabsFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUICommentsAndVotesFailureResponse tripsUICommentsAndVotesFailureResponseFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIComments"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUICommentsFromJson = C38907f0.f150776a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUICommentsFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUICommentsAndVotesTabs"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUICommentsAndVotesTabsFromJson = C38887a0.f150706a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUICommentsAndVotesTabsFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUICommentsAndVotesFailureResponse"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUICommentsAndVotesFailureResponseFromJson = C38946q.f150924a.fromJson(reader, customScalarAdapters);
        }
        return new SharedUIAndroid_TripItemCommentsAndVotesQuery.TripItemCommentsAndVotes(strFromJson, tripsUICommentsFromJson, tripsUICommentsAndVotesTabsFromJson, tripsUICommentsAndVotesFailureResponseFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SharedUIAndroid_TripItemCommentsAndVotesQuery.TripItemCommentsAndVotes value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getTripsUIComments() != null) {
            C38907f0.f150776a.toJson(writer, customScalarAdapters, value.getTripsUIComments());
        }
        if (value.getTripsUICommentsAndVotesTabs() != null) {
            C38887a0.f150706a.toJson(writer, customScalarAdapters, value.getTripsUICommentsAndVotesTabs());
        }
        if (value.getTripsUICommentsAndVotesFailureResponse() != null) {
            C38946q.f150924a.toJson(writer, customScalarAdapters, value.getTripsUICommentsAndVotesFailureResponse());
        }
    }
}
