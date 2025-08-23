package com.expedia.trips.provider;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;
import sw3.C70105e;
import sw3.C70127v;

/* compiled from: TripsTemplateProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/trips/provider/TripsTemplateProviderUtil;", "", "<init>", "()V", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Lsw3/b;", "getJson", "()Lsw3/b;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
final class TripsTemplateProviderUtil {

    @NotNull
    public static final TripsTemplateProviderUtil INSTANCE = new TripsTemplateProviderUtil();

    @NotNull
    private static final AbstractC70099b json = C70127v.m218836b(null, new Function1() { // from class: com.expedia.trips.provider.r
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return TripsTemplateProviderUtil.json$lambda$0((C70105e) obj);
        }
    }, 1, null);

    private TripsTemplateProviderUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(C70105e Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m218767e(true);
        return Unit.f159932a;
    }

    @NotNull
    public final AbstractC70099b getJson() {
        return json;
    }
}
