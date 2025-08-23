package da0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import da0.TripsUINoteSheetContent;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUINoteSheetContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lda0/t;", "Lma/a;", "Lda0/n;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lda0/n;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lda0/n;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: da0.t */
/* loaded from: classes16.dex */
public final class C21438t implements InterfaceC46460a<TripsUINoteSheetContent> {

    /* renamed from: a */
    @NotNull
    public static final C21438t f73987a = new C21438t();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("date", "disclaimer", "note", "submitButton", "time");

    /* renamed from: c */
    public static final int f73989c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUINoteSheetContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUINoteSheetContent.Date date = null;
        TripsUINoteSheetContent.Disclaimer disclaimer = null;
        TripsUINoteSheetContent.Note note = null;
        TripsUINoteSheetContent.SubmitButton submitButton = null;
        TripsUINoteSheetContent.Time time = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                date = (TripsUINoteSheetContent.Date) C46463b.m146339c(C21433o.f73972a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                disclaimer = (TripsUINoteSheetContent.Disclaimer) C46463b.m146338b(C46463b.m146339c(C21434p.f73975a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                note = (TripsUINoteSheetContent.Note) C46463b.m146339c(C21435q.f73978a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                submitButton = (TripsUINoteSheetContent.SubmitButton) C46463b.m146339c(C21436r.f73981a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                time = (TripsUINoteSheetContent.Time) C46463b.m146339c(C21437s.f73984a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (date == null) {
            C46471f.m146418a(reader, "date");
            throw new KotlinNothingValueException();
        }
        if (note == null) {
            C46471f.m146418a(reader, "note");
            throw new KotlinNothingValueException();
        }
        if (submitButton == null) {
            C46471f.m146418a(reader, "submitButton");
            throw new KotlinNothingValueException();
        }
        if (time != null) {
            return new TripsUINoteSheetContent(date, disclaimer, note, submitButton, time);
        }
        C46471f.m146418a(reader, "time");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUINoteSheetContent value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("date");
        C46463b.m146339c(C21433o.f73972a, true).toJson(writer, customScalarAdapters, value.getDate());
        writer.mo193593r0("disclaimer");
        C46463b.m146338b(C46463b.m146339c(C21434p.f73975a, true)).toJson(writer, customScalarAdapters, value.getDisclaimer());
        writer.mo193593r0("note");
        C46463b.m146339c(C21435q.f73978a, true).toJson(writer, customScalarAdapters, value.getNote());
        writer.mo193593r0("submitButton");
        C46463b.m146339c(C21436r.f73981a, true).toJson(writer, customScalarAdapters, value.getSubmitButton());
        writer.mo193593r0("time");
        C46463b.m146339c(C21437s.f73984a, true).toJson(writer, customScalarAdapters, value.getTime());
    }
}
