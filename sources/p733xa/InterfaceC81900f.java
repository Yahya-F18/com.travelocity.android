package p733xa;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import p616ta.C71954s;

/* compiled from: RecordDatabase.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b`\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\tH&¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0004H&¢\u0006\u0004\b\u001d\u0010\u001cø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001eÀ\u0006\u0001"}, m122960d2 = {"Lxa/f;", "", "", Element.JSON_PROPERTY_KEY, "Lta/s;", "b", "(Ljava/lang/String;)Lta/s;", "", C20312i.a.f69511n, "", PhoneLaunchActivity.TAG, "(Ljava/util/Collection;)Ljava/util/List;", "e", "()Ljava/util/List;", "T", "", "noEnclosing", "Lkotlin/Function0;", "body", "h", "(ZLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "delete", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "record", "g", "(Lta/s;)V", "d", "apollo-normalized-cache-sqlite_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xa.f */
/* loaded from: classes12.dex */
public interface InterfaceC81900f {
    /* renamed from: c */
    static /* synthetic */ Object m259372c(InterfaceC81900f interfaceC81900f, boolean z14, Function0 function0, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transaction");
        }
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return interfaceC81900f.mo259371h(z14, function0);
    }

    /* renamed from: a */
    void mo259365a();

    /* renamed from: b */
    C71954s mo259366b(@NotNull String key);

    /* renamed from: d */
    void mo259367d(@NotNull C71954s record);

    void delete(@NotNull String key);

    @NotNull
    /* renamed from: e */
    List<C71954s> mo259368e();

    @NotNull
    /* renamed from: f */
    List<C71954s> mo259369f(@NotNull Collection<String> keys);

    /* renamed from: g */
    void mo259370g(@NotNull C71954s record);

    /* renamed from: h */
    <T> T mo259371h(boolean noEnclosing, @NotNull Function0<? extends T> body);
}
