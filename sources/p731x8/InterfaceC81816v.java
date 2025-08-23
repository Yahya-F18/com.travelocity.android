package p731x8;

import android.annotation.SuppressLint;
import androidx.view.AbstractC4088e0;
import androidx.work.C4902g;
import androidx.work.C4903g0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p731x8.C81815u;

/* compiled from: WorkSpecDao.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0018\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0019\u0010\nJ\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH'¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH'¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\"\u0010\u0018J\u0017\u0010#\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b#\u0010\u0018J\u001f\u0010%\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0014H'¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b'\u0010(J)\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u000e0*2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH'¢\u0006\u0004\b,\u0010-J\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020+0\u000e2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b.\u0010\u0011J\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b/\u0010\u0011J\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u00100\u001a\u00020\u0007H'¢\u0006\u0004\b1\u0010\u0011J\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b2\u0010\u0011J\u000f\u00104\u001a\u000203H'¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u001eH'¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0014H'¢\u0006\u0004\b9\u0010:J\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010;\u001a\u00020\u0014H'¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\b>\u0010?J\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010@\u001a\u00020\u0014H'¢\u0006\u0004\bA\u0010=J\u0015\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\bB\u0010?J\u0015\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\bC\u0010?J\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010D\u001a\u00020\u001eH'¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\bG\u0010\u0006J\u000f\u0010H\u001a\u00020\u0014H'¢\u0006\u0004\bH\u0010:J\u001f\u0010J\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010I\u001a\u00020\u0014H'¢\u0006\u0004\bJ\u0010&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006KÀ\u0006\u0001"}, m122960d2 = {"Lx8/v;", "", "Lx8/u;", "workSpec", "", "n", "(Lx8/u;)V", "", "id", "delete", "(Ljava/lang/String;)V", "u", "(Ljava/lang/String;)Lx8/u;", "name", "", "Lx8/u$b;", "x", "(Ljava/lang/String;)Ljava/util/List;", "Landroidx/work/g0$c;", "state", "", "i", "(Landroidx/work/g0$c;Ljava/lang/String;)I", "d", "(Ljava/lang/String;)I", "r", "Landroidx/work/g;", "output", "z", "(Ljava/lang/String;Landroidx/work/g;)V", "", "enqueueTime", "j", "(Ljava/lang/String;J)V", "C", "m", "overrideGeneration", "q", "(Ljava/lang/String;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Landroidx/work/g0$c;", "ids", "Landroidx/lifecycle/e0;", "Lx8/u$c;", "o", "(Ljava/util/List;)Landroidx/lifecycle/e0;", "g", PhoneLaunchActivity.TAG, "tag", "e", "b", "", "k", "()Z", "startTime", "w", "(Ljava/lang/String;J)I", Defaults.ABLY_VERSION_PARAM, "()I", "schedulerLimit", "y", "(I)Ljava/util/List;", "l", "()Ljava/util/List;", "maxLimit", "h", "t", "A", "startingAt", "s", "(J)Ljava/util/List;", "B", "p", "stopReason", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SuppressLint({"UnknownNullness"})
/* renamed from: x8.v */
/* loaded from: classes12.dex */
public interface InterfaceC81816v {
    @NotNull
    /* renamed from: A */
    List<C81815u> mo259161A();

    /* renamed from: B */
    void mo259162B(@NotNull C81815u workSpec);

    /* renamed from: C */
    int mo259163C(@NotNull String id4);

    /* renamed from: a */
    void mo259164a(@NotNull String id4, int stopReason);

    @NotNull
    /* renamed from: b */
    List<String> mo259165b(@NotNull String name);

    /* renamed from: c */
    C4903g0.c mo259166c(@NotNull String id4);

    /* renamed from: d */
    int mo259167d(@NotNull String id4);

    void delete(@NotNull String id4);

    @NotNull
    /* renamed from: e */
    List<String> mo259168e(@NotNull String tag);

    @NotNull
    /* renamed from: f */
    List<C4902g> mo259169f(@NotNull String id4);

    @NotNull
    /* renamed from: g */
    List<C81815u.WorkInfoPojo> mo259170g(@NotNull String name);

    @NotNull
    /* renamed from: h */
    List<C81815u> mo259171h(int maxLimit);

    /* renamed from: i */
    int mo259172i(@NotNull C4903g0.c state, @NotNull String id4);

    /* renamed from: j */
    void mo259173j(@NotNull String id4, long enqueueTime);

    /* renamed from: k */
    boolean mo259174k();

    @NotNull
    /* renamed from: l */
    List<C81815u> mo259175l();

    /* renamed from: m */
    int mo259176m(@NotNull String id4);

    /* renamed from: n */
    void mo259177n(@NotNull C81815u workSpec);

    @NotNull
    /* renamed from: o */
    AbstractC4088e0<List<C81815u.WorkInfoPojo>> mo259178o(@NotNull List<String> ids);

    /* renamed from: p */
    int mo259179p();

    /* renamed from: q */
    void mo259180q(@NotNull String id4, int overrideGeneration);

    /* renamed from: r */
    void mo259181r(@NotNull String id4);

    @NotNull
    /* renamed from: s */
    List<C81815u> mo259182s(long startingAt);

    @NotNull
    /* renamed from: t */
    List<C81815u> mo259183t();

    /* renamed from: u */
    C81815u mo259184u(@NotNull String id4);

    /* renamed from: v */
    int mo259185v();

    /* renamed from: w */
    int mo259186w(@NotNull String id4, long startTime);

    @NotNull
    /* renamed from: x */
    List<C81815u.IdAndState> mo259187x(@NotNull String name);

    @NotNull
    /* renamed from: y */
    List<C81815u> mo259188y(int schedulerLimit);

    /* renamed from: z */
    void mo259189z(@NotNull String id4, @NotNull C4902g output);
}
