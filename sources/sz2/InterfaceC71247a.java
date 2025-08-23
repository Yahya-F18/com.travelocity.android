package sz2;

import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationPermissionRequester.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001\u000fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lsz2/a;", "", "Landroid/content/Context;", "context", "", "shouldShowPermission", "(Landroid/content/Context;)Z", "Lsz2/a$a;", "source", "", "onPermissionRequested", "(Lsz2/a$a;)V", "isGranted", "onPermissionResult", "(Landroid/content/Context;ZLsz2/a$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sz2.a */
/* loaded from: classes2.dex */
public interface InterfaceC71247a {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: NotificationPermissionRequester.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lsz2/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sz2.a$a */
    public static final class a {

        /* renamed from: d */
        public static final a f285451d = new a("COMMUNICATION_NOTIFICATION_CENTER_EMPTY_STATE", 0);

        /* renamed from: e */
        public static final a f285452e = new a("COMMUNICATION_MESSAGES_TAB_EMPTY_STATE", 1);

        /* renamed from: f */
        public static final a f285453f = new a("COMMUNICATION_NOTIFICATION_CENTER_POPULATED_STATE", 2);

        /* renamed from: g */
        public static final /* synthetic */ a[] f285454g;

        /* renamed from: h */
        public static final /* synthetic */ EnumEntries f285455h;

        static {
            a[] aVarArrM222901a = m222901a();
            f285454g = aVarArrM222901a;
            f285455h = EnumEntriesKt.m123683a(aVarArrM222901a);
        }

        public a(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ a[] m222901a() {
            return new a[]{f285451d, f285452e, f285453f};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f285454g.clone();
        }
    }

    void onPermissionRequested(@NotNull a source);

    void onPermissionResult(@NotNull Context context, boolean isGranted, @NotNull a source);

    boolean shouldShowPermission(@NotNull Context context);
}
