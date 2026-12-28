import SiteLayout from "@/components/SiteLayout";
import PageHeader from "@/components/PageHeader";
import EmptyState from "@/components/EmptyState";
export default function LibraryPage(){return <SiteLayout><main className="container-page py-12"><PageHeader eyebrow="YOUR COLLECTION" title="Game library" description="Keep your favorite discoveries together. Games you save will appear here."/><EmptyState title="Your library is waiting" description="Explore IndieHeaven, discover games you love and add them to your personal collection."/></main></SiteLayout>}
