package com.expedia.profile.personalinfo;

import aw3.InterfaceC5604i;
import com.expedia.bookings.apollographql.type.GraphQLPairInput;
import com.expedia.bookings.platformfeatures.result.EGResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: GQLFragmentSource.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J2\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H¦@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/personalinfo/GQLFragmentSubmitSource;", "Lcom/expedia/profile/personalinfo/GQLFragmentSource;", "", "actionContext", "", "Lcom/expedia/bookings/apollographql/type/GraphQLPairInput;", "graphQLPairInputs", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/m0;", "performSubmitAndGetComponent", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface GQLFragmentSubmitSource extends GQLFragmentSource {
    Object performSubmitAndGetComponent(@NotNull String str, @NotNull List<GraphQLPairInput> list, @NotNull Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>> continuation);
}
