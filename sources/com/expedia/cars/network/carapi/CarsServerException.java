package com.expedia.cars.network.carapi;

import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsServerException.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/cars/network/carapi/CarsServerException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exceptionMessage", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getExtensions", "()Ljava/util/Map;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsServerException extends Exception {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, Object> extensions;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarsServerException(String str, @NotNull Map<String, ? extends Object> extensions) {
        super(str);
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.extensions = extensions;
    }

    @NotNull
    public final Map<String, Object> getExtensions() {
        return this.extensions;
    }
}
