package androidx.room;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.database.SQLException;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Pair;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p767y7.C84907c;
import p767y7.C84909e;
import p767y7.C84910f;
import p767y7.InterfaceC84911g;
import p767y7.InterfaceC84912h;
import p767y7.InterfaceC84914j;
import p767y7.InterfaceC84915k;

/* compiled from: AutoClosingRoomOpenHelper.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0011!\"B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006#"}, m122960d2 = {"Landroidx/room/d;", "Ly7/h;", "Landroidx/room/i;", "delegate", "Landroidx/room/c;", "autoCloser", "<init>", "(Ly7/h;Landroidx/room/c;)V", "", "enabled", "", "setWriteAheadLoggingEnabled", "(Z)V", "close", "()V", "d", "Ly7/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ly7/h;", "e", "Landroidx/room/c;", "Landroidx/room/d$a;", PhoneLaunchActivity.TAG, "Landroidx/room/d$a;", "autoClosingDb", "", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "Ly7/g;", "getWritableDatabase", "()Ly7/g;", "writableDatabase", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.room.d */
/* loaded from: classes12.dex */
public final class C4728d implements InterfaceC84912h, InterfaceC4738i {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84912h delegate;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final C4726c autoCloser;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final a autoClosingDb;

    /* compiled from: AutoClosingRoomOpenHelper.kt */
    @Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJE\u0010)\u001a\u00020!2\u0006\u0010 \u001a\u00020\t2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\t2\u0012\u0010(\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010'\u0018\u00010&H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010,J)\u0010.\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0010\u0010-\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010'0&H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0014R\u0016\u00106\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00108\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0014R(\u0010=\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0:\u0018\u0001098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, m122960d2 = {"Landroidx/room/d$a;", "Ly7/g;", "Landroidx/room/c;", "autoCloser", "<init>", "(Landroidx/room/c;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "", "sql", "Ly7/k;", "B0", "(Ljava/lang/String;)Ly7/k;", "o", "t", "h0", "d0", "", "U0", "()Z", "query", "Landroid/database/Cursor;", "M0", "(Ljava/lang/String;)Landroid/database/Cursor;", "Ly7/j;", "C", "(Ly7/j;)Landroid/database/Cursor;", "Landroid/os/CancellationSignal;", "cancellationSignal", "Q0", "(Ly7/j;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "table", "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "whereClause", "", "", "whereArgs", "I0", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "R", "(Ljava/lang/String;)V", "bindArgs", "e0", "(Ljava/lang/String;[Ljava/lang/Object;)V", "close", "d", "Landroidx/room/c;", "isOpen", "getPath", "()Ljava/lang/String;", "path", "X0", "isWriteAheadLoggingEnabled", "", "Landroid/util/Pair;", "p", "()Ljava/util/List;", "attachedDbs", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.room.d$a */
    public static final class a implements InterfaceC84911g {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final C4726c autoCloser;

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0005\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Ly7/g;", "obj", "", "Landroid/util/Pair;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/g;)Ljava/util/List;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.room.d$a$a, reason: collision with other inner class name */
        public static final class C89268a extends Lambda implements Function1<InterfaceC84911g, List<? extends Pair<String, String>>> {

            /* renamed from: d */
            public static final C89268a f26084d = new C89268a();

            public C89268a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<Pair<String, String>> invoke(@NotNull InterfaceC84911g obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.mo22687p();
            }
        }

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ly7/g;", "db", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/g;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.room.d$a$b */
        public static final class b extends Lambda implements Function1<InterfaceC84911g, Object> {

            /* renamed from: d */
            public final /* synthetic */ String f26085d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(1);
                this.f26085d = str;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull InterfaceC84911g db4) throws SQLException {
                Intrinsics.checkNotNullParameter(db4, "db");
                db4.mo22679R(this.f26085d);
                return null;
            }
        }

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ly7/g;", "db", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/g;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.room.d$a$c */
        public static final class c extends Lambda implements Function1<InterfaceC84911g, Object> {

            /* renamed from: d */
            public final /* synthetic */ String f26086d;

            /* renamed from: e */
            public final /* synthetic */ Object[] f26087e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, Object[] objArr) {
                super(1);
                this.f26086d = str;
                this.f26087e = objArr;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull InterfaceC84911g db4) throws SQLException {
                Intrinsics.checkNotNullParameter(db4, "db");
                db4.mo22684e0(this.f26086d, this.f26087e);
                return null;
            }
        }

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.room.d$a$d */
        public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<InterfaceC84911g, Boolean> {

            /* renamed from: d */
            public static final d f26088d = new d();

            public d() {
                super(1, InterfaceC84911g.class, "inTransaction", "inTransaction()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(@NotNull InterfaceC84911g p04) {
                Intrinsics.checkNotNullParameter(p04, "p0");
                return Boolean.valueOf(p04.mo22680U0());
            }
        }

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ly7/g;", "db", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/g;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.room.d$a$e */
        public static final class e extends Lambda implements Function1<InterfaceC84911g, Boolean> {

            /* renamed from: d */
            public static final e f26089d = new e();

            public e() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(@NotNull InterfaceC84911g db4) {
                Intrinsics.checkNotNullParameter(db4, "db");
                return Boolean.valueOf(db4.mo22681X0());
            }
        }

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ly7/g;", "obj", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/g;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.room.d$a$f */
        public static final class f extends Lambda implements Function1<InterfaceC84911g, String> {

            /* renamed from: d */
            public static final f f26090d = new f();

            public f() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(@NotNull InterfaceC84911g obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.getPath();
            }
        }

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ly7/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/g;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.room.d$a$g */
        public static final class g extends Lambda implements Function1<InterfaceC84911g, Object> {

            /* renamed from: d */
            public static final g f26091d = new g();

            public g() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull InterfaceC84911g it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        }

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ly7/g;", "db", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/g;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.room.d$a$h */
        public static final class h extends Lambda implements Function1<InterfaceC84911g, Integer> {

            /* renamed from: d */
            public final /* synthetic */ String f26092d;

            /* renamed from: e */
            public final /* synthetic */ int f26093e;

            /* renamed from: f */
            public final /* synthetic */ ContentValues f26094f;

            /* renamed from: g */
            public final /* synthetic */ String f26095g;

            /* renamed from: h */
            public final /* synthetic */ Object[] f26096h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(String str, int i14, ContentValues contentValues, String str2, Object[] objArr) {
                super(1);
                this.f26092d = str;
                this.f26093e = i14;
                this.f26094f = contentValues;
                this.f26095g = str2;
                this.f26096h = objArr;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(@NotNull InterfaceC84911g db4) {
                Intrinsics.checkNotNullParameter(db4, "db");
                return Integer.valueOf(db4.mo22676I0(this.f26092d, this.f26093e, this.f26094f, this.f26095g, this.f26096h));
            }
        }

        public a(@NotNull C4726c autoCloser) {
            Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.autoCloser = autoCloser;
        }

        @Override // p767y7.InterfaceC84911g
        @NotNull
        /* renamed from: B0 */
        public InterfaceC84915k mo22674B0(@NotNull String sql) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            return new b(sql, this.autoCloser);
        }

        @Override // p767y7.InterfaceC84911g
        @NotNull
        /* renamed from: C */
        public Cursor mo22675C(@NotNull InterfaceC84914j query) {
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new c(this.autoCloser.m22668j().mo22675C(query), this.autoCloser);
            } catch (Throwable th4) {
                this.autoCloser.m22664e();
                throw th4;
            }
        }

        @Override // p767y7.InterfaceC84911g
        /* renamed from: I0 */
        public int mo22676I0(@NotNull String table, int conflictAlgorithm, @NotNull ContentValues values, String whereClause, Object[] whereArgs) {
            Intrinsics.checkNotNullParameter(table, "table");
            Intrinsics.checkNotNullParameter(values, "values");
            return ((Number) this.autoCloser.m22665g(new h(table, conflictAlgorithm, values, whereClause, whereArgs))).intValue();
        }

        @Override // p767y7.InterfaceC84911g
        @NotNull
        /* renamed from: M0 */
        public Cursor mo22677M0(@NotNull String query) {
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new c(this.autoCloser.m22668j().mo22677M0(query), this.autoCloser);
            } catch (Throwable th4) {
                this.autoCloser.m22664e();
                throw th4;
            }
        }

        @Override // p767y7.InterfaceC84911g
        @NotNull
        /* renamed from: Q0 */
        public Cursor mo22678Q0(@NotNull InterfaceC84914j query, CancellationSignal cancellationSignal) {
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new c(this.autoCloser.m22668j().mo22678Q0(query, cancellationSignal), this.autoCloser);
            } catch (Throwable th4) {
                this.autoCloser.m22664e();
                throw th4;
            }
        }

        @Override // p767y7.InterfaceC84911g
        /* renamed from: R */
        public void mo22679R(@NotNull String sql) throws SQLException {
            Intrinsics.checkNotNullParameter(sql, "sql");
            this.autoCloser.m22665g(new b(sql));
        }

        @Override // p767y7.InterfaceC84911g
        /* renamed from: U0 */
        public boolean mo22680U0() {
            if (this.autoCloser.getDelegateDatabase() == null) {
                return false;
            }
            return ((Boolean) this.autoCloser.m22665g(d.f26088d)).booleanValue();
        }

        @Override // p767y7.InterfaceC84911g
        /* renamed from: X0 */
        public boolean mo22681X0() {
            return ((Boolean) this.autoCloser.m22665g(e.f26089d)).booleanValue();
        }

        /* renamed from: a */
        public final void m22682a() {
            this.autoCloser.m22665g(g.f26091d);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.autoCloser.m22663d();
        }

        @Override // p767y7.InterfaceC84911g
        /* renamed from: d0 */
        public void mo22683d0() {
            Unit unit;
            InterfaceC84911g delegateDatabase = this.autoCloser.getDelegateDatabase();
            if (delegateDatabase != null) {
                delegateDatabase.mo22683d0();
                unit = Unit.f159932a;
            } else {
                unit = null;
            }
            if (unit == null) {
                throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null");
            }
        }

        @Override // p767y7.InterfaceC84911g
        /* renamed from: e0 */
        public void mo22684e0(@NotNull String sql, @NotNull Object[] bindArgs) throws SQLException {
            Intrinsics.checkNotNullParameter(sql, "sql");
            Intrinsics.checkNotNullParameter(bindArgs, "bindArgs");
            this.autoCloser.m22665g(new c(sql, bindArgs));
        }

        @Override // p767y7.InterfaceC84911g
        public String getPath() {
            return (String) this.autoCloser.m22665g(f.f26090d);
        }

        @Override // p767y7.InterfaceC84911g
        /* renamed from: h0 */
        public void mo22685h0() {
            if (this.autoCloser.getDelegateDatabase() == null) {
                throw new IllegalStateException("End transaction called but delegateDb is null");
            }
            try {
                InterfaceC84911g delegateDatabase = this.autoCloser.getDelegateDatabase();
                Intrinsics.m123812g(delegateDatabase);
                delegateDatabase.mo22685h0();
            } finally {
                this.autoCloser.m22664e();
            }
        }

        @Override // p767y7.InterfaceC84911g
        public boolean isOpen() {
            InterfaceC84911g delegateDatabase = this.autoCloser.getDelegateDatabase();
            if (delegateDatabase == null) {
                return false;
            }
            return delegateDatabase.isOpen();
        }

        @Override // p767y7.InterfaceC84911g
        /* renamed from: o */
        public void mo22686o() {
            try {
                this.autoCloser.m22668j().mo22686o();
            } catch (Throwable th4) {
                this.autoCloser.m22664e();
                throw th4;
            }
        }

        @Override // p767y7.InterfaceC84911g
        /* renamed from: p */
        public List<Pair<String, String>> mo22687p() {
            return (List) this.autoCloser.m22665g(C89268a.f26084d);
        }

        @Override // p767y7.InterfaceC84911g
        /* renamed from: t */
        public void mo22688t() {
            try {
                this.autoCloser.m22668j().mo22688t();
            } catch (Throwable th4) {
                this.autoCloser.m22664e();
                throw th4;
            }
        }
    }

    /* compiled from: AutoClosingRoomOpenHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\tH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\fH\u0097\u0001¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0012\u001a\n \n*\u0004\u0018\u00010\u00110\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0017\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\u00160\u0016H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u0019\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\u00160\u0016H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u0018J \u0010\u001a\u001a\n \n*\u0004\u0018\u00010\u00160\u00162\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ6\u0010\u001d\u001a(\u0012\f\u0012\n \n*\u0004\u0018\u00010\u00160\u0016 \n*\u0014\u0012\u000e\b\u0001\u0012\n \n*\u0004\u0018\u00010\u00160\u0016\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\u001f\u0010\u0015J\u0018\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b!\u0010\"J\u0018\u0010$\u001a\n \n*\u0004\u0018\u00010#0#H\u0096\u0001¢\u0006\u0004\b$\u0010%J\u0018\u0010'\u001a\u00020&2\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b'\u0010(J\u0018\u0010)\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b)\u0010*J\u0018\u0010,\u001a\u00020+2\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b.\u0010\u0015J\u0018\u00100\u001a\u00020/2\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b0\u00101J \u00102\u001a\n \n*\u0004\u0018\u00010\u00160\u00162\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b2\u0010\u001bJ\u0018\u00103\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b3\u0010*J\u0010\u00105\u001a\u000204H\u0096\u0001¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u000204H\u0096\u0001¢\u0006\u0004\b7\u00106J\u0010\u00108\u001a\u000204H\u0096\u0001¢\u0006\u0004\b8\u00106J\u0010\u00109\u001a\u000204H\u0096\u0001¢\u0006\u0004\b9\u00106J\u0010\u0010:\u001a\u000204H\u0096\u0001¢\u0006\u0004\b:\u00106J\u0010\u0010;\u001a\u000204H\u0096\u0001¢\u0006\u0004\b;\u00106J\u0018\u0010<\u001a\u0002042\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b<\u0010=J\u0018\u0010>\u001a\u0002042\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b>\u0010=J\u0010\u0010?\u001a\u000204H\u0096\u0001¢\u0006\u0004\b?\u00106J\u0010\u0010@\u001a\u000204H\u0096\u0001¢\u0006\u0004\b@\u00106J\u0010\u0010A\u001a\u000204H\u0096\u0001¢\u0006\u0004\bA\u00106J\u0018\u0010B\u001a\u0002042\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\bB\u0010=J\u0010\u0010C\u001a\u000204H\u0096\u0001¢\u0006\u0004\bC\u00106J \u0010E\u001a\u00020\f2\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010D0DH\u0096\u0001¢\u0006\u0004\bE\u0010FJ \u0010H\u001a\u00020\f2\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010G0GH\u0096\u0001¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u000204H\u0097\u0001¢\u0006\u0004\bJ\u00106J(\u0010K\u001a\n \n*\u0004\u0018\u00010#0#2\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010#0#H\u0096\u0001¢\u0006\u0004\bK\u0010LJ0\u0010O\u001a\u00020\f2\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010M0M2\u000e\u0010\u000b\u001a\n \n*\u0004\u0018\u00010N0NH\u0096\u0001¢\u0006\u0004\bO\u0010PJ \u0010Q\u001a\u00020\f2\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010D0DH\u0096\u0001¢\u0006\u0004\bQ\u0010FJ \u0010R\u001a\u00020\f2\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010G0GH\u0096\u0001¢\u0006\u0004\bR\u0010IJ\u000f\u0010S\u001a\u00020\fH\u0016¢\u0006\u0004\bS\u0010\u0010J%\u0010W\u001a\u00020\f2\u0006\u0010T\u001a\u00020M2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020N0UH\u0017¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020NH\u0017¢\u0006\u0004\bY\u0010ZJ\u0015\u0010[\u001a\b\u0012\u0004\u0012\u00020N0UH\u0017¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\f2\u0006\u0010]\u001a\u00020#H\u0017¢\u0006\u0004\b^\u0010_R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010c¨\u0006d"}, m122960d2 = {"Landroidx/room/d$c;", "Landroid/database/Cursor;", "delegate", "Landroidx/room/c;", "autoCloser", "<init>", "(Landroid/database/Cursor;Landroidx/room/c;)V", "", "p0", "Landroid/database/CharArrayBuffer;", "kotlin.jvm.PlatformType", "p1", "", "copyStringToBuffer", "(ILandroid/database/CharArrayBuffer;)V", "deactivate", "()V", "", "getBlob", "(I)[B", "getColumnCount", "()I", "", "getColumnIndex", "(Ljava/lang/String;)I", "getColumnIndexOrThrow", "getColumnName", "(I)Ljava/lang/String;", "", "getColumnNames", "()[Ljava/lang/String;", "getCount", "", "getDouble", "(I)D", "Landroid/os/Bundle;", "getExtras", "()Landroid/os/Bundle;", "", "getFloat", "(I)F", "getInt", "(I)I", "", "getLong", "(I)J", "getPosition", "", "getShort", "(I)S", "getString", "getType", "", "getWantsAllOnMoveCalls", "()Z", "isAfterLast", "isBeforeFirst", "isClosed", "isFirst", "isLast", "isNull", "(I)Z", "move", "moveToFirst", "moveToLast", "moveToNext", "moveToPosition", "moveToPrevious", "Landroid/database/ContentObserver;", "registerContentObserver", "(Landroid/database/ContentObserver;)V", "Landroid/database/DataSetObserver;", "registerDataSetObserver", "(Landroid/database/DataSetObserver;)V", "requery", "respond", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "Landroid/content/ContentResolver;", "Landroid/net/Uri;", "setNotificationUri", "(Landroid/content/ContentResolver;Landroid/net/Uri;)V", "unregisterContentObserver", "unregisterDataSetObserver", "close", "cr", "", "uris", "setNotificationUris", "(Landroid/content/ContentResolver;Ljava/util/List;)V", "getNotificationUri", "()Landroid/net/Uri;", "getNotificationUris", "()Ljava/util/List;", "extras", "setExtras", "(Landroid/os/Bundle;)V", "d", "Landroid/database/Cursor;", "e", "Landroidx/room/c;", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.room.d$c */
    public static final class c implements Cursor {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Cursor delegate;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final C4726c autoCloser;

        public c(@NotNull Cursor delegate, @NotNull C4726c autoCloser) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.delegate = delegate;
            this.autoCloser = autoCloser;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.delegate.close();
            this.autoCloser.m22664e();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int p04, CharArrayBuffer p14) {
            this.delegate.copyStringToBuffer(p04, p14);
        }

        @Override // android.database.Cursor
        @Deprecated
        public void deactivate() {
            this.delegate.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int p04) {
            return this.delegate.getBlob(p04);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.delegate.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String p04) {
            return this.delegate.getColumnIndex(p04);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String p04) {
            return this.delegate.getColumnIndexOrThrow(p04);
        }

        @Override // android.database.Cursor
        public String getColumnName(int p04) {
            return this.delegate.getColumnName(p04);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.delegate.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.delegate.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int p04) {
            return this.delegate.getDouble(p04);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.delegate.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int p04) {
            return this.delegate.getFloat(p04);
        }

        @Override // android.database.Cursor
        public int getInt(int p04) {
            return this.delegate.getInt(p04);
        }

        @Override // android.database.Cursor
        public long getLong(int p04) {
            return this.delegate.getLong(p04);
        }

        @Override // android.database.Cursor
        @NotNull
        public Uri getNotificationUri() {
            return C84907c.m267130a(this.delegate);
        }

        @Override // android.database.Cursor
        @NotNull
        public List<Uri> getNotificationUris() {
            return C84910f.m267134a(this.delegate);
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.delegate.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int p04) {
            return this.delegate.getShort(p04);
        }

        @Override // android.database.Cursor
        public String getString(int p04) {
            return this.delegate.getString(p04);
        }

        @Override // android.database.Cursor
        public int getType(int p04) {
            return this.delegate.getType(p04);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.delegate.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.delegate.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.delegate.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.delegate.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.delegate.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.delegate.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int p04) {
            return this.delegate.isNull(p04);
        }

        @Override // android.database.Cursor
        public boolean move(int p04) {
            return this.delegate.move(p04);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.delegate.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.delegate.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.delegate.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int p04) {
            return this.delegate.moveToPosition(p04);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.delegate.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver p04) {
            this.delegate.registerContentObserver(p04);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver p04) {
            this.delegate.registerDataSetObserver(p04);
        }

        @Override // android.database.Cursor
        @Deprecated
        public boolean requery() {
            return this.delegate.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle p04) {
            return this.delegate.respond(p04);
        }

        @Override // android.database.Cursor
        public void setExtras(@NotNull Bundle extras) {
            Intrinsics.checkNotNullParameter(extras, "extras");
            C84909e.m267133a(this.delegate, extras);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver p04, Uri p14) {
            this.delegate.setNotificationUri(p04, p14);
        }

        @Override // android.database.Cursor
        public void setNotificationUris(@NotNull ContentResolver cr4, @NotNull List<? extends Uri> uris) {
            Intrinsics.checkNotNullParameter(cr4, "cr");
            Intrinsics.checkNotNullParameter(uris, "uris");
            C84910f.m267135b(this.delegate, cr4, uris);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver p04) {
            this.delegate.unregisterContentObserver(p04);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver p04) {
            this.delegate.unregisterDataSetObserver(p04);
        }
    }

    public C4728d(@NotNull InterfaceC84912h delegate, @NotNull C4726c autoCloser) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.delegate = delegate;
        this.autoCloser = autoCloser;
        autoCloser.m22669k(getDelegate());
        this.autoClosingDb = new a(autoCloser);
    }

    @Override // androidx.room.InterfaceC4738i
    @NotNull
    /* renamed from: a, reason: from getter */
    public InterfaceC84912h getDelegate() {
        return this.delegate;
    }

    @Override // p767y7.InterfaceC84912h, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.autoClosingDb.close();
    }

    @Override // p767y7.InterfaceC84912h
    /* renamed from: getDatabaseName */
    public String getName() {
        return this.delegate.getName();
    }

    @Override // p767y7.InterfaceC84912h
    @NotNull
    public InterfaceC84911g getWritableDatabase() {
        this.autoClosingDb.m22682a();
        return this.autoClosingDb;
    }

    @Override // p767y7.InterfaceC84912h
    public void setWriteAheadLoggingEnabled(boolean enabled) {
        this.delegate.setWriteAheadLoggingEnabled(enabled);
    }

    /* compiled from: AutoClosingRoomOpenHelper.kt */
    @Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010\"\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001f2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u0001H\u0002¢\u0006\u0004\b%\u0010&J!\u0010)\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010,R(\u00101\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010(0-j\n\u0012\u0006\u0012\u0004\u0018\u00010(`.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, m122960d2 = {"Landroidx/room/d$b;", "Ly7/k;", "", "sql", "Landroidx/room/c;", "autoCloser", "<init>", "(Ljava/lang/String;Landroidx/room/c;)V", "", "close", "()V", "", "q", "()I", "", "v0", "()J", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "L", "(I)V", "value", "G", "(IJ)V", "", "X", "(ID)V", "i", "(ILjava/lang/String;)V", "", "H", "(I[B)V", "T", "Lkotlin/Function1;", "block", "d", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "supportSQLiteStatement", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ly7/k;)V", "bindIndex", "", "e", "(ILjava/lang/Object;)V", "Ljava/lang/String;", "Landroidx/room/c;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", PhoneLaunchActivity.TAG, "Ljava/util/ArrayList;", "binds", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.room.d$b */
    public static final class b implements InterfaceC84915k {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String sql;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final C4726c autoCloser;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final ArrayList<Object> binds;

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ly7/k;", "obj", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/k;)Ljava/lang/Long;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.room.d$b$a */
        public static final class a extends Lambda implements Function1<InterfaceC84915k, Long> {

            /* renamed from: d */
            public static final a f26100d = new a();

            public a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Long invoke(@NotNull InterfaceC84915k obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                return Long.valueOf(obj.mo22703v0());
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Ly7/g;", "db", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/g;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.room.d$b$b, reason: collision with other inner class name */
        public static final class C89269b<T> extends Lambda implements Function1<InterfaceC84911g, T> {

            /* renamed from: e */
            public final /* synthetic */ Function1<InterfaceC84915k, T> f26102e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89269b(Function1<? super InterfaceC84915k, ? extends T> function1) {
                super(1);
                this.f26102e = function1;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final T invoke(@NotNull InterfaceC84911g db4) {
                Intrinsics.checkNotNullParameter(db4, "db");
                InterfaceC84915k interfaceC84915kMo22674B0 = db4.mo22674B0(b.this.sql);
                b.this.m22699c(interfaceC84915kMo22674B0);
                return this.f26102e.invoke(interfaceC84915kMo22674B0);
            }
        }

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ly7/k;", "obj", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/k;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.room.d$b$c */
        public static final class c extends Lambda implements Function1<InterfaceC84915k, Integer> {

            /* renamed from: d */
            public static final c f26103d = new c();

            public c() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(@NotNull InterfaceC84915k obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                return Integer.valueOf(obj.mo22702q());
            }
        }

        public b(@NotNull String sql, @NotNull C4726c autoCloser) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.sql = sql;
            this.autoCloser = autoCloser;
            this.binds = new ArrayList<>();
        }

        @Override // p767y7.InterfaceC84913i
        /* renamed from: G */
        public void mo22648G(int index, long value) {
            m22701e(index, Long.valueOf(value));
        }

        @Override // p767y7.InterfaceC84913i
        /* renamed from: H */
        public void mo22649H(int index, @NotNull byte[] value) {
            Intrinsics.checkNotNullParameter(value, "value");
            m22701e(index, value);
        }

        @Override // p767y7.InterfaceC84913i
        /* renamed from: L */
        public void mo22650L(int index) {
            m22701e(index, null);
        }

        @Override // p767y7.InterfaceC84913i
        /* renamed from: X */
        public void mo22651X(int index, double value) {
            m22701e(index, Double.valueOf(value));
        }

        /* renamed from: c */
        public final void m22699c(InterfaceC84915k supportSQLiteStatement) {
            Iterator<T> it = this.binds.iterator();
            int i14 = 0;
            while (it.hasNext()) {
                it.next();
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                Object obj = this.binds.get(i14);
                if (obj == null) {
                    supportSQLiteStatement.mo22650L(i15);
                } else if (obj instanceof Long) {
                    supportSQLiteStatement.mo22648G(i15, ((Number) obj).longValue());
                } else if (obj instanceof Double) {
                    supportSQLiteStatement.mo22651X(i15, ((Number) obj).doubleValue());
                } else if (obj instanceof String) {
                    supportSQLiteStatement.mo22656i(i15, (String) obj);
                } else if (obj instanceof byte[]) {
                    supportSQLiteStatement.mo22649H(i15, (byte[]) obj);
                }
                i14 = i15;
            }
        }

        /* renamed from: d */
        public final <T> T m22700d(Function1<? super InterfaceC84915k, ? extends T> block) {
            return (T) this.autoCloser.m22665g(new C89269b(block));
        }

        /* renamed from: e */
        public final void m22701e(int bindIndex, Object value) {
            int size;
            int i14 = bindIndex - 1;
            if (i14 >= this.binds.size() && (size = this.binds.size()) <= i14) {
                while (true) {
                    this.binds.add(null);
                    if (size == i14) {
                        break;
                    } else {
                        size++;
                    }
                }
            }
            this.binds.set(i14, value);
        }

        @Override // p767y7.InterfaceC84913i
        /* renamed from: i */
        public void mo22656i(int index, @NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            m22701e(index, value);
        }

        @Override // p767y7.InterfaceC84915k
        /* renamed from: q */
        public int mo22702q() {
            return ((Number) m22700d(c.f26103d)).intValue();
        }

        @Override // p767y7.InterfaceC84915k
        /* renamed from: v0 */
        public long mo22703v0() {
            return ((Number) m22700d(a.f26100d)).longValue();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }
}
