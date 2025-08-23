package ma;

import com.apollographql.apollo.exception.NullOrMissingField;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;

/* compiled from: Assertions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lqa/f;", "jsonReader", "", "name", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Ljava/lang/String;)Ljava/lang/Void;", "apollo-api"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "com/apollographql/apollo/api/Assertions")
@SourceDebugExtension
/* renamed from: ma.g */
/* loaded from: classes12.dex */
public final /* synthetic */ class C46473g {
    @NotNull
    /* renamed from: a */
    public static final Void m146422a(@NotNull InterfaceC62144f jsonReader, @NotNull String name) {
        Intrinsics.checkNotNullParameter(jsonReader, "jsonReader");
        Intrinsics.checkNotNullParameter(name, "name");
        throw new NullOrMissingField("Field '" + name + "' is missing or null at path " + jsonReader.getPath());
    }
}
