package dh0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import eh0.AbstractC24753d;
import ff0.EnumC27078c;
import ff0.InterfaceC27076a;
import ff0.InterfaceC27077b;
import ff0.RawBatchEvent;
import hf0.InterfaceC32015a;
import ig0.C34216d;
import ig0.InterfaceC34215c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vh0.ViewEvent;

/* compiled from: RumDataWriter.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Ldh0/c;", "Lff0/a;", "", "Lig0/c;", "eventSerializer", "Leh0/d;", "eventMetaSerializer", "Lhf0/a;", "sdkCore", "<init>", "(Lig0/c;Lig0/c;Lhf0/a;)V", "Lff0/b;", "writer", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lff0/c;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lff0/b;Ljava/lang/Object;Lff0/c;)Z", "data", "", "rawData", "", "b", "(Ljava/lang/Object;[B)V", "Lig0/c;", "getEventSerializer$dd_sdk_android_rum_release", "()Lig0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lhf0/a;", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: dh0.c */
/* loaded from: classes17.dex */
public final class C21817c implements InterfaceC27076a<Object> {

    /* renamed from: e */
    @NotNull
    public static final byte[] f75506e = new byte[0];

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC34215c<Object> eventSerializer;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC34215c<AbstractC24753d> eventMetaSerializer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC32015a sdkCore;

    public C21817c(@NotNull InterfaceC34215c<Object> eventSerializer, @NotNull InterfaceC34215c<AbstractC24753d> eventMetaSerializer, @NotNull InterfaceC32015a sdkCore) {
        Intrinsics.checkNotNullParameter(eventSerializer, "eventSerializer");
        Intrinsics.checkNotNullParameter(eventMetaSerializer, "eventMetaSerializer");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        this.eventSerializer = eventSerializer;
        this.eventMetaSerializer = eventMetaSerializer;
        this.sdkCore = sdkCore;
    }

    @Override // ff0.InterfaceC27076a
    /* renamed from: a */
    public boolean mo64080a(@NotNull InterfaceC27077b writer, @NotNull Object element, @NotNull EnumC27078c eventType) {
        RawBatchEvent rawBatchEvent;
        boolean zMo80390a;
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        byte[] bArrM101937a = C34216d.m101937a(this.eventSerializer, element, this.sdkCore.mo63813g());
        if (bArrM101937a == null) {
            return false;
        }
        if (element instanceof ViewEvent) {
            ViewEvent viewEvent = (ViewEvent) element;
            byte[] bArrM101937a2 = C34216d.m101937a(this.eventMetaSerializer, new AbstractC24753d.View(viewEvent.getView().getId(), viewEvent.getDd().getDocumentVersion()), this.sdkCore.mo63813g());
            if (bArrM101937a2 == null) {
                bArrM101937a2 = f75506e;
            }
            rawBatchEvent = new RawBatchEvent(bArrM101937a, bArrM101937a2);
        } else {
            rawBatchEvent = new RawBatchEvent(bArrM101937a, null, 2, null);
        }
        synchronized (this) {
            zMo80390a = writer.mo80390a(rawBatchEvent, null, eventType);
            if (zMo80390a) {
                m64081b(element, bArrM101937a);
            }
        }
        return zMo80390a;
    }

    /* renamed from: b */
    public final void m64081b(@NotNull Object data, @NotNull byte[] rawData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        if (data instanceof ViewEvent) {
            this.sdkCore.mo94798x(rawData);
        }
    }
}
