package p607t1;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParserException;
import p306i1.C33471b;
import p332j1.AndroidVectorParser;
import p332j1.C35910c;
import p607t1.C71325d;

/* compiled from: VectorResources.android.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0018\u00010\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "theme", "res", "Landroid/content/res/XmlResourceParser;", "parser", "", "changingConfigurations", "Lt1/d$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Lt1/d$a;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t1.j */
/* loaded from: classes.dex */
public final class C71331j {
    @NotNull
    /* renamed from: a */
    public static final C71325d.ImageVectorEntry m223059a(Resources.Theme theme, @NotNull Resources resources, @NotNull XmlResourceParser xmlResourceParser, int i14) throws XmlPullParserException, IOException, IllegalArgumentException {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        AndroidVectorParser androidVectorParser = new AndroidVectorParser(xmlResourceParser, 0, 2, null);
        C33471b.a aVarM107393a = C35910c.m107393a(androidVectorParser, resources, theme, attributeSetAsAttributeSet);
        int iM107399g = 0;
        while (!C35910c.m107396d(xmlResourceParser)) {
            iM107399g = C35910c.m107399g(androidVectorParser, resources, attributeSetAsAttributeSet, theme, aVarM107393a, iM107399g);
            xmlResourceParser.next();
        }
        return new C71325d.ImageVectorEntry(aVarM107393a.m99228f(), i14);
    }
}
