package p204e9;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p173d9.InterfaceC21374b;
import p173d9.InterfaceC21375c;

/* compiled from: AndroidSqliteDriver.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, m122960d2 = {"Le9/a;", "Ld9/c;", "Landroid/database/Cursor;", "cursor", "", "windowSizeBytes", "<init>", "(Landroid/database/Cursor;Ljava/lang/Long;)V", "Ld9/b$b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "getString", "(I)Ljava/lang/String;", "getLong", "(I)Ljava/lang/Long;", "Landroid/database/Cursor;", "sqldelight-android-driver_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: e9.a */
/* loaded from: classes12.dex */
public final class C24334a implements InterfaceC21375c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Cursor cursor;

    public C24334a(@NotNull Cursor cursor, Long l14) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.cursor = cursor;
        if (l14 == null || !(cursor instanceof AbstractWindowedCursor)) {
            return;
        }
        C24339f.m71940a((AbstractWindowedCursor) cursor, l14.longValue());
    }

    @NotNull
    /* renamed from: a */
    public Object m71922a() {
        return InterfaceC21374b.b.m62743b(Boolean.valueOf(this.cursor.moveToNext()));
    }

    @Override // p173d9.InterfaceC21375c
    public Long getLong(int index) {
        if (this.cursor.isNull(index)) {
            return null;
        }
        return Long.valueOf(this.cursor.getLong(index));
    }

    @Override // p173d9.InterfaceC21375c
    public String getString(int index) {
        if (this.cursor.isNull(index)) {
            return null;
        }
        return this.cursor.getString(index);
    }

    @Override // p173d9.InterfaceC21375c
    public /* bridge */ /* synthetic */ InterfaceC21374b next() {
        return InterfaceC21374b.b.m62742a(m71922a());
    }
}
