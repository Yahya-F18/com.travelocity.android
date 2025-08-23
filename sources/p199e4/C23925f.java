package p199e4;

import com.activeandroid.DatabaseHelper;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p229f4.C26334a;
import p229f4.C26335b;
import xv3.InterfaceC84103o0;

/* compiled from: DataStoreFactory.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ji\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Le4/f;", "", "<init>", "()V", "T", "Le4/j;", "serializer", "Lf4/b;", "corruptionHandler", "", "Le4/c;", DatabaseHelper.MIGRATION_PATH, "Lxv3/o0;", "scope", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "Le4/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Le4/j;Lf4/b;Ljava/util/List;Lxv3/o0;Lkotlin/jvm/functions/Function0;)Le4/e;", "datastore-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: e4.f */
/* loaded from: classes.dex */
public final class C23925f {

    /* renamed from: a */
    @NotNull
    public static final C23925f f83955a = new C23925f();

    @JvmOverloads
    @NotNull
    /* renamed from: a */
    public final <T> InterfaceC23924e<T> m70361a(@NotNull InterfaceC23929j<T> serializer, C26335b<T> corruptionHandler, @NotNull List<? extends InterfaceC23922c<T>> migrations, @NotNull InterfaceC84103o0 scope, @NotNull Function0<? extends File> produceFile) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        if (corruptionHandler == null) {
            corruptionHandler = (C26335b<T>) new C26334a();
        }
        return new C23931l(produceFile, serializer, C41062e.m123518e(C23923d.INSTANCE.m70356b(migrations)), corruptionHandler, scope);
    }
}
