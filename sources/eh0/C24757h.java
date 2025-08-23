package eh0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eh0.AbstractC24753d;
import ff0.RawBatchEvent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import uf0.InterfaceC75585j;

/* compiled from: RumViewEventFilter.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Leh0/h;", "", "Luf0/j;", "", "Leh0/d;", "eventMetaDeserializer", "<init>", "(Luf0/j;)V", "", "Lff0/f;", "batch", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "Luf0/j;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eh0.h */
/* loaded from: classes17.dex */
public final class C24757h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC75585j<byte[], AbstractC24753d> eventMetaDeserializer;

    public C24757h(@NotNull InterfaceC75585j<byte[], AbstractC24753d> eventMetaDeserializer) {
        Intrinsics.checkNotNullParameter(eventMetaDeserializer, "eventMetaDeserializer");
        this.eventMetaDeserializer = eventMetaDeserializer;
    }

    @NotNull
    /* renamed from: a */
    public final List<RawBatchEvent> m73458a(@NotNull List<RawBatchEvent> batch) {
        Intrinsics.checkNotNullParameter(batch, "batch");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        List<RawBatchEvent> list = batch;
        for (RawBatchEvent rawBatchEvent : list) {
            AbstractC24753d abstractC24753dMo28426a = this.eventMetaDeserializer.mo28426a(rawBatchEvent.getMetadata());
            if (abstractC24753dMo28426a instanceof AbstractC24753d.View) {
                Pair pairM122991a = TuplesKt.m122991a(rawBatchEvent, abstractC24753dMo28426a);
                linkedHashMap2.put(pairM122991a.m122970e(), pairM122991a.m122971f());
                AbstractC24753d.View view = (AbstractC24753d.View) abstractC24753dMo28426a;
                String viewId = view.getViewId();
                long documentVersion = view.getDocumentVersion();
                Long l14 = (Long) linkedHashMap.get(viewId);
                if (l14 == null) {
                    linkedHashMap.put(viewId, Long.valueOf(documentVersion));
                } else {
                    linkedHashMap.put(viewId, Long.valueOf(Math.max(documentVersion, l14.longValue())));
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            RawBatchEvent rawBatchEvent2 = (RawBatchEvent) obj;
            if (linkedHashMap2.containsKey(rawBatchEvent2)) {
                AbstractC24753d.View view2 = (AbstractC24753d.View) C41077t.m123591k(linkedHashMap2, rawBatchEvent2);
                if (view2.getDocumentVersion() == ((Number) C41077t.m123591k(linkedHashMap, view2.getViewId())).longValue()) {
                }
            }
            arrayList.add(obj);
        }
        return arrayList;
    }
}
