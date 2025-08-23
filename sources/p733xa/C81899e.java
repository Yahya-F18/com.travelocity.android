package p733xa;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p058c9.InterfaceC7640g;
import p058c9.InterfaceC7643j;
import p616ta.C71954s;
import p770ya.C85146p;
import p770ya.RecordForKey;
import p770ya.Records;
import p770ya.RecordsForKeys;
import ua.C75305c;

/* compiled from: JsonRecordDatabase.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\"¨\u0006#"}, m122960d2 = {"Lxa/e;", "Lxa/f;", "Lya/p;", "jsonQueries", "<init>", "(Lya/p;)V", "", Element.JSON_PROPERTY_KEY, "Lta/s;", "b", "(Ljava/lang/String;)Lta/s;", "", C20312i.a.f69511n, "", PhoneLaunchActivity.TAG, "(Ljava/util/Collection;)Ljava/util/List;", "T", "", "noEnclosing", "Lkotlin/Function0;", "body", "h", "(ZLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "delete", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "record", "g", "(Lta/s;)V", "d", "e", "()Ljava/util/List;", "Lya/p;", "apollo-normalized-cache-sqlite_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xa.e */
/* loaded from: classes12.dex */
public final class C81899e implements InterfaceC81900f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C85146p jsonQueries;

    public C81899e(@NotNull C85146p jsonQueries) {
        Intrinsics.checkNotNullParameter(jsonQueries, "jsonQueries");
        this.jsonQueries = jsonQueries;
    }

    /* renamed from: j */
    public static final Object m259364j(Function0 function0, InterfaceC7643j transactionWithResult) {
        Intrinsics.checkNotNullParameter(transactionWithResult, "$this$transactionWithResult");
        return function0.invoke();
    }

    @Override // p733xa.InterfaceC81900f
    /* renamed from: a */
    public void mo259365a() {
        this.jsonQueries.m267699z();
    }

    @Override // p733xa.InterfaceC81900f
    /* renamed from: b */
    public C71954s mo259366b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        List<RecordForKey> listM31728b = this.jsonQueries.m267691E(key).m31728b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM31728b, 10));
        for (RecordForKey recordForKey : listM31728b) {
            arrayList.add(C75305c.f304192a.m236120a(recordForKey.getKey(), recordForKey.getRecord()));
        }
        return (C71954s) CollectionsKt.m123326c1(arrayList);
    }

    @Override // p733xa.InterfaceC81900f
    /* renamed from: d */
    public void mo259367d(@NotNull C71954s record) {
        Intrinsics.checkNotNullParameter(record, "record");
        this.jsonQueries.m267697Q(C75305c.f304192a.m236122c(record), record.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String());
    }

    @Override // p733xa.InterfaceC81900f
    public void delete(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.jsonQueries.m267698w(key);
    }

    @Override // p733xa.InterfaceC81900f
    @NotNull
    /* renamed from: e */
    public List<C71954s> mo259368e() {
        List<Records> listM31728b = this.jsonQueries.m267695M().m31728b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM31728b, 10));
        for (Records records : listM31728b) {
            arrayList.add(C75305c.f304192a.m236120a(records.getKey(), records.getRecord()));
        }
        return arrayList;
    }

    @Override // p733xa.InterfaceC81900f
    @NotNull
    /* renamed from: f */
    public List<C71954s> mo259369f(@NotNull Collection<String> keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        List<RecordsForKeys> listM31728b = this.jsonQueries.m267693I(keys).m31728b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM31728b, 10));
        for (RecordsForKeys recordsForKeys : listM31728b) {
            arrayList.add(C75305c.f304192a.m236120a(recordsForKeys.getKey(), recordsForKeys.getRecord()));
        }
        return arrayList;
    }

    @Override // p733xa.InterfaceC81900f
    /* renamed from: g */
    public void mo259370g(@NotNull C71954s record) {
        Intrinsics.checkNotNullParameter(record, "record");
        this.jsonQueries.m267690B(record.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String(), C75305c.f304192a.m236122c(record));
    }

    @Override // p733xa.InterfaceC81900f
    /* renamed from: h */
    public <T> T mo259371h(boolean noEnclosing, @NotNull final Function0<? extends T> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return (T) InterfaceC7640g.a.m31735a(this.jsonQueries, false, new Function1() { // from class: xa.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C81899e.m259364j(body, (InterfaceC7643j) obj);
            }
        }, 1, null);
    }
}
