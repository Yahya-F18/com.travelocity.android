package qf0;

import android.util.Log;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: LogcatLogHandler.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0013B4\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R5\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lqf0/a;", "", "", "tag", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", BranchConstants.BRANCH_EVENT_LEVEL, "", "predicate", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Z", GrowthMobileProviderImpl.MESSAGE, "", "throwable", "", "b", "(ILjava/lang/String;Ljava/lang/Throwable;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "Ljava/lang/String;", "getTag$dd_sdk_android_core_release", "Lkotlin/jvm/functions/Function1;", "getPredicate$dd_sdk_android_core_release", "()Lkotlin/jvm/functions/Function1;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: qf0.a */
/* loaded from: classes17.dex */
public final class C62291a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String tag;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, Boolean> predicate;

    /* compiled from: LogcatLogHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: qf0.a$a */
    public static final class a extends Lambda implements Function1<Integer, Boolean> {

        /* renamed from: d */
        public static final a f248164d = new a();

        public a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m194073a(int i14) {
            return Boolean.TRUE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
            return m194073a(num.intValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C62291a(@NotNull String tag, @NotNull Function1<? super Integer, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.tag = tag;
        this.predicate = predicate;
    }

    /* renamed from: a */
    public final boolean m194070a(int level) {
        return this.predicate.invoke(Integer.valueOf(level)).booleanValue();
    }

    /* renamed from: b */
    public final void m194071b(int level, @NotNull String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.predicate.invoke(Integer.valueOf(level)).booleanValue()) {
            String strM194072c = m194072c();
            Log.println(level, strM194072c, message);
            if (throwable != null) {
                Log.println(level, strM194072c, Log.getStackTraceString(throwable));
            }
        }
    }

    /* renamed from: c */
    public final String m194072c() {
        this.tag.length();
        return this.tag;
    }

    public /* synthetic */ C62291a(String str, Function1 function1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? a.f248164d : function1);
    }
}
