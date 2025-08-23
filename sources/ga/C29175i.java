package ga;

import android.graphics.PointF;
import ba.C6259b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.io.IOException;
import p284ha.AbstractC31649c;

/* compiled from: DocumentDataParser.java */
/* renamed from: ga.i */
/* loaded from: classes12.dex */
public class C29175i implements InterfaceC29186n0<C6259b> {

    /* renamed from: a */
    public static final C29175i f108303a = new C29175i();

    /* renamed from: b */
    public static final AbstractC31649c.a f108304b = AbstractC31649c.a.m94031a("t", PhoneLaunchActivity.TAG, "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // ga.InterfaceC29186n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C6259b mo86816a(AbstractC31649c abstractC31649c, float f14) throws IOException {
        C6259b.a aVar = C6259b.a.CENTER;
        abstractC31649c.mo94023c();
        C6259b.a aVar2 = aVar;
        String strNextString = null;
        String strNextString2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        int iNextInt = 0;
        int iM86877d = 0;
        int iM86877d2 = 0;
        boolean zNextBoolean = true;
        while (abstractC31649c.hasNext()) {
            switch (abstractC31649c.mo94028l(f108304b)) {
                case 0:
                    strNextString = abstractC31649c.nextString();
                    break;
                case 1:
                    strNextString2 = abstractC31649c.nextString();
                    break;
                case 2:
                    fNextDouble = (float) abstractC31649c.nextDouble();
                    break;
                case 3:
                    int iNextInt2 = abstractC31649c.nextInt();
                    aVar2 = C6259b.a.CENTER;
                    if (iNextInt2 <= aVar2.ordinal() && iNextInt2 >= 0) {
                        aVar2 = C6259b.a.values()[iNextInt2];
                        break;
                    } else {
                        break;
                    }
                    break;
                case 4:
                    iNextInt = abstractC31649c.nextInt();
                    break;
                case 5:
                    fNextDouble2 = (float) abstractC31649c.nextDouble();
                    break;
                case 6:
                    fNextDouble3 = (float) abstractC31649c.nextDouble();
                    break;
                case 7:
                    iM86877d = C29191s.m86877d(abstractC31649c);
                    break;
                case 8:
                    iM86877d2 = C29191s.m86877d(abstractC31649c);
                    break;
                case 9:
                    fNextDouble4 = (float) abstractC31649c.nextDouble();
                    break;
                case 10:
                    zNextBoolean = abstractC31649c.nextBoolean();
                    break;
                case 11:
                    abstractC31649c.mo94022b();
                    PointF pointF3 = new PointF(((float) abstractC31649c.nextDouble()) * f14, ((float) abstractC31649c.nextDouble()) * f14);
                    abstractC31649c.mo94024d();
                    pointF = pointF3;
                    break;
                case 12:
                    abstractC31649c.mo94022b();
                    PointF pointF4 = new PointF(((float) abstractC31649c.nextDouble()) * f14, ((float) abstractC31649c.nextDouble()) * f14);
                    abstractC31649c.mo94024d();
                    pointF2 = pointF4;
                    break;
                default:
                    abstractC31649c.mo94029m();
                    abstractC31649c.skipValue();
                    break;
            }
        }
        abstractC31649c.mo94025e();
        return new C6259b(strNextString, strNextString2, fNextDouble, aVar2, iNextInt, fNextDouble2, fNextDouble3, iM86877d, iM86877d2, fNextDouble4, zNextBoolean, pointF, pointF2);
    }
}
