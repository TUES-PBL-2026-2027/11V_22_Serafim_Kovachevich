import SiteLayout from "@/components/SiteLayout";
import PageHeader from "@/components/PageHeader";
import EmptyState from "@/components/EmptyState";
export default function NotificationsPage(){return <SiteLayout><main className="container-page py-12"><PageHeader eyebrow="STAY IN THE LOOP" title="Notifications" description="Updates about your games, teams, followed developers and competitions."/><EmptyState title="You're all caught up" description="New followers, team invitations, competition updates and community activity will appear here."/></main></SiteLayout>}
