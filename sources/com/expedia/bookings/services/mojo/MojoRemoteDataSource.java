package com.expedia.bookings.services.mojo;

import com.expedia.bookings.services.mojo.MojoMutation;
import com.expedia.bookings.services.repo.GraphDataSource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p550qs.MojoSectionQuery;

/* compiled from: MojoRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J6\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\b\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/services/mojo/MojoRemoteDataSource;", "Lcom/expedia/bookings/services/repo/GraphDataSource;", "Lcom/expedia/bookings/services/mojo/MojoParams;", "Lqs/b$b;", "", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "", GraphQLAction.JSON_PROPERTY_VARIABLES, GraphQLAction.JSON_PROPERTY_DOCUMENT, "Lma/e;", "Lcom/expedia/bookings/services/mojo/MojoMutation$MojoMutationData;", "mojoMutation", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface MojoRemoteDataSource extends GraphDataSource<MojoParams, MojoSectionQuery.Data> {
    Object mojoMutation(@NotNull String str, @NotNull Map<?, ?> map, @NotNull String str2, @NotNull Continuation<? super C46469e<MojoMutation.MojoMutationData>> continuation);
}
